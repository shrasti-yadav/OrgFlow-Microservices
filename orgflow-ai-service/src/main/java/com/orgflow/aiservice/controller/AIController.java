package com.orgflow.aiservice.controller;
import com.orgflow.aiservice.dto.MatchRequest;
import com.orgflow.aiservice.dto.MatchResponse;
import com.orgflow.aiservice.service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AIController {
    private final AIService aiService;
    @PostMapping("/match") public ResponseEntity<MatchResponse> match(@RequestBody MatchRequest req) { return ResponseEntity.ok(aiService.findBestMatch(req.getProjectId())); }
}
