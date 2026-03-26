package com.proximus.chiefai.service;

import com.proximus.chiefai.model.Task;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;
import java.util.Map;

@Service
public class JiraService {

    @Value("${jira.url}")
    private String url;

    @Value("${jira.email}")
    private String email;

    @Value("${jira.api.token}")
    private String token;

    @Value("${jira.project.key}")
    private String project;

    private final RestTemplate restTemplate = new RestTemplate();

    public void create(Task task) {

        String api = url + "/rest/api/3/issue";
        String auth = Base64.getEncoder()
                .encodeToString((email + ":" + token).getBytes());

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Basic " + auth);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = Map.of(
                "fields", Map.of(
                        "project", Map.of("key", project),
                        "summary", task.task(),
                        "issuetype", Map.of("name", "Task")
                )
        );

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        restTemplate.postForEntity(api, entity, String.class);

        System.out.println("Jira created: " + task.task());
    }
}