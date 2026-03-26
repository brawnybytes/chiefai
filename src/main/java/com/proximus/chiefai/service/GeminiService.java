package com.proximus.chiefai.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.proximus.chiefai.model.TaskResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper mapper = new ObjectMapper();

    public TaskResult process(String email) throws Exception {

        String prompt = """
                Extract tasks from email.
                Return JSON:
                {"intent":"CREATE_TASK or NO_ACTION","tasks":[{"task":"","owner":"","deadline":""}]}
                Email:
                """ + email;
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent?key=" + apiKey;

        Map<String, Object> body = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(Map.of("text", prompt)))
                )
        );

        ResponseEntity<Map> res = restTemplate.postForEntity(url, body, Map.class);

        String text = extract(res.getBody());
        text = text.replace("```json", "").replace("```", "").trim();

        return mapper.readValue(text, TaskResult.class);
    }

    private String extract(Map body) {
        List candidates = (List) body.get("candidates");
        Map content = (Map) ((Map) candidates.get(0)).get("content");
        List parts = (List) content.get("parts");
        return (String) ((Map) parts.get(0)).get("text");
    }
}