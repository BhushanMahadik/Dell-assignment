package com.example.Dell_assignment.controller;

import com.example.Dell_assignment.model.MatchResult;
import com.example.Dell_assignment.model.Transaction;
import com.example.Dell_assignment.service.MatchingService;
import com.example.Dell_assignment.service.SemanticSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class MatchingController {

    private final MatchingService matchingService;
    private final SemanticSearchService semanticService;

    @GetMapping("/match/{transactionId}")
    public Map<String, Object> match(@PathVariable String transactionId) {
        List<MatchResult> results = matchingService.matchUsers(transactionId);
        return Map.of(
                "users", results,
                "total_number_of_matches", results.size()
        );
    }

    @GetMapping("/semantic-search")
    public Map<String, Object> semantic(@RequestParam String query) {
        List<Map<String, Object>> results = semanticService.search(query);

        return Map.of(
                "transactions", results,
                "total_number_of_tokens_used", query.split("\\s+").length
        );
    }


}

