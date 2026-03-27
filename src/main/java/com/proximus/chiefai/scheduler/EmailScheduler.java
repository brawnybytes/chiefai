package com.proximus.chiefai.scheduler;

import com.proximus.chiefai.service.ChiefAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
public class EmailScheduler {

    @Autowired
    private ChiefAIService service;

    @Scheduled(fixedDelay = 5000) // every 5 seconds
    public void run() {
        try {
            System.out.println("Checking emails...");
            service.processEmails();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}