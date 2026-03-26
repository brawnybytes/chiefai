package com.proximus.chiefai.service;

import jakarta.mail.*;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.search.AndTerm;
import jakarta.mail.search.FlagTerm;
import jakarta.mail.search.FromStringTerm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

@Service
public class EmailReaderService {

    @Value("${mail.host}")
    private String host;

    @Value("${mail.port}")
    private String port;

    @Value("${mail.username}")
    private String username;

    @Value("${mail.password}")
    private String password;

    public List<String> fetchUnreadEmails(String senderEmail) throws Exception {

        List<String> emails = new ArrayList<>();

        // setup IMAP properties
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        props.put("mail.imap.host", host);
        props.put("mail.imap.port", port);
        props.put("mail.imap.ssl.enable", "true");
        props.put("mail.imap.auth", "true");

        // Create session
        Session session = Session.getInstance(props);

        // Connect to Gmail
        Store store = session.getStore("imaps");
        store.connect(host, username, password);

        // Open Inbox
        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_WRITE);

        // Fetch unread emails from specific sender
        FlagTerm unseenFlagTerm = new FlagTerm(new Flags(Flags.Flag.SEEN), false);
        FromStringTerm fromTerm = new FromStringTerm(senderEmail);
        AndTerm searchTerm = new AndTerm(unseenFlagTerm, fromTerm);
        Message[] messages = inbox.search(searchTerm);

        System.out.println("Unread emails from " + senderEmail + ": " + messages.length);

        for (Message msg : messages) {
            String subject = msg.getSubject();
            String content = extractText(msg);
            String fullEmail = "Subject: " + subject + "\n" + content;
            emails.add(fullEmail);

            // Mark as read
            msg.setFlag(Flags.Flag.SEEN, true);
        }

        // Close connections
        inbox.close(false);
        store.close();

        return emails;
    }

    /**
     * Extract text from email (handles plain + HTML + multipart)
     */
    private String extractText(Part part) throws Exception {

        if (part.isMimeType("text/plain")) {
            return part.getContent().toString();
        }

        if (part.isMimeType("text/html")) {
            return stripHtml(part.getContent().toString());
        }

        if (part.isMimeType("multipart/*")) {
            MimeMultipart multipart = (MimeMultipart) part.getContent();
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < multipart.getCount(); i++) {
                BodyPart bodyPart = multipart.getBodyPart(i);
                result.append(extractText(bodyPart));
            }

            return result.toString();
        }

        return "";
    }

    /**
     * Remove HTML tags (simple cleanup)
     */
    private String stripHtml(String html) {
        return html
                .replaceAll("<[^>]*>", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }
}