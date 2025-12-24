package com.example.Dell_assignment.service;

import com.example.Dell_assignment.model.Transaction;
import com.example.Dell_assignment.util.CsvLoader;
import com.example.Dell_assignment.util.SimilarityUtils;
import com.example.Dell_assignment.util.TextNormalizer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SemanticSearchService {

    private final CsvLoader loader;

    /**
     * Returns semantic search results with similarity > 0.3
     */
    public List<Map<String, Object>> search(String query) {

        if (query == null || query.isBlank()) {
            return List.of();
        }

        String normalizedQuery = TextNormalizer.normalize(query);

        return loader.getTransactions().stream()  // use getter for private access
                .map(tx -> {
                    String normalizedDesc = TextNormalizer.normalize(tx.getDescription());
                    double similarity = SimilarityUtils.fuzzy(normalizedQuery, normalizedDesc);

                    Map<String, Object> map = new HashMap<>();
                    map.put("transaction", tx);
                    map.put("similarity", similarity);
                    return map;
                })
                .filter(entry -> (double) entry.get("similarity") > 0.3)
                .sorted((a, b) -> Double.compare((double) b.get("similarity"), (double) a.get("similarity")))
                .map(entry -> {
                    Transaction tx = (Transaction) entry.get("transaction");
                    Map<String, Object> result = new HashMap<>();
                    result.put("id", tx.getId());
                    result.put("embedding", round((double) entry.get("similarity"))); // renaming similarity → embedding
                    return result;
                })
                .collect(Collectors.toList());
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
