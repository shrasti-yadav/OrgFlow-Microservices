package com.orgflow.aiservice.service.impl;

import com.orgflow.aiservice.dto.MatchResponse;
import com.orgflow.aiservice.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AIServiceImpl implements AIService {

    private final RestTemplate restTemplate;

    @Value("${ai.api.key}")
    private String apiKey;

    @Value("${ai.api.url}")
    private String apiUrl;

    @Override
    public MatchResponse findBestMatch(Long projectId) {
        try {
            // 1. Fetch Project
            String projectUrl = "http://localhost:8080/projects/" + projectId;
            Map<String, Object> project = restTemplate.getForObject(projectUrl, Map.class);
            if (project == null) throw new RuntimeException("Project not found");
            
            String projectName = (String) project.get("projectName");
            String requiredSkills = (String) project.get("requiredSkills");

            // 2. Fetch Employees
            String employeeUrl = "http://localhost:8080/employees";
            List<Map<String, Object>> employees = restTemplate.getForObject(employeeUrl, List.class);
            if (employees == null || employees.isEmpty()) throw new RuntimeException("No employees found");

            StringBuilder empList = new StringBuilder();
            for (Map<String, Object> emp : employees) {
                empList.append(String.format("- ID:%s, Name:%s %s, Skills:%s\n", emp.get("id"), emp.get("firstName"), emp.get("lastName"), emp.get("skills")));
            }

            String prompt = String.format(
                "Act as an HR Expert. Find the best matching employee from the list for this project. Respond ONLY in format: Id|Name|Percentage|Reasoning\n\nProject: %s\nSkills: %s\n\nEmployees:\n%s",
                projectName, requiredSkills, empList.toString()
            );

            return callGroqAI(prompt);

        } catch (Exception e) {
            return MatchResponse.builder().bestEmployeeName("Error").matchPercentage("0%").reasoning("System Error: " + e.getMessage()).build();
        }
    }

    private MatchResponse callGroqAI(String prompt) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "llama3-8b-8192"); 
            
            List<Map<String, Object>> messages = new ArrayList<>();
            Map<String, Object> message = new HashMap<>();
            message.put("role", "user");
            message.put("content", prompt);
            messages.add(message);
            
            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.1);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, entity, Map.class);

            if (response.getBody() != null && response.getBody().containsKey("choices")) {
                List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
                Map<String, Object> messageMap = (Map<String, Object>) choices.get(0).get("message");
                String aiText = (String) messageMap.get("content");

                String cleanedText = aiText.trim().split("\n")[0].replace("**", "");
                String[] result = cleanedText.split("\\|");
                
                if (result.length >= 4) {
                    return MatchResponse.builder()
                            .employeeId(Long.parseLong(result[0].trim()))
                            .bestEmployeeName(result[1].trim())
                            .matchPercentage(result[2].trim())
                            .reasoning(result[3].trim())
                            .build();
                }
            }
        } catch (Exception e) {
            System.err.println("Groq API Error: " + e.getMessage());
        }
        return MatchResponse.builder().bestEmployeeName("No match").matchPercentage("0%").reasoning("AI could not find a match.").build();
    }
}
