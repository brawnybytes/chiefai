package com.proximus.chiefai.service;


import com.proximus.chiefai.model.Task;
import com.proximus.chiefai.model.TaskResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChiefAIService {

    @Autowired
    private EmailReaderService emailService;

    @Autowired
    private GeminiService gemini;

    @Autowired
    private JiraService jira;

    public void processEmails() throws Exception {

        List<String> emails = emailService.fetchUnreadEmails("rohitkori00@gmail.com");

        for (String email : emails) {

            TaskResult result = gemini.process(email);

            if ("CREATE_TASK".equals(result.intent())) {
                for (Task t : result.tasks()) {
                    jira.create(t);
                }
            } else {
                System.out.println("No action");
            }
        }
    }
}