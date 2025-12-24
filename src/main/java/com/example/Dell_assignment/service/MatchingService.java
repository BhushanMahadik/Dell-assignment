package com.example.Dell_assignment.service;

import com.example.Dell_assignment.model.MatchResult;
import com.example.Dell_assignment.model.Transaction;
import com.example.Dell_assignment.util.CsvLoader;
import com.example.Dell_assignment.util.SimilarityUtils;
import com.example.Dell_assignment.util.TextNormalizer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchingService {

    private final CsvLoader loader;

    public List<MatchResult> matchUsers(String transactionId) {

        Transaction tx = loader.getTransactions().stream()
                .filter(t -> t.getId().equalsIgnoreCase(transactionId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        String normalizedDesc = TextNormalizer.normalize(tx.getDescription());

        if (normalizedDesc.isBlank()) {
            return List.of(); // no matches
        }

        return loader.getUsers().stream()
                .map(user -> {
                    String normalizedName = TextNormalizer.normalize(user.getName());

                    double fuzzyScore = tokenFuzzyScore(normalizedDesc, normalizedName);
                    double exactScore = normalizedDesc.contains(normalizedName) ? 1.0 : 0.0;

                    double finalScore = (0.7 * fuzzyScore) + (0.3 * exactScore);

                    return new MatchResult(user.getId(), round(finalScore));
                })
                .filter(r -> r.getMatchMetric() >= 0.2)
                .sorted((a, b) -> Double.compare(b.getMatchMetric(), a.getMatchMetric()))
                .toList();
    }

    private double tokenFuzzyScore(String description, String name) {
        String[] descTokens = description.split(" ");
        String[] nameTokens = name.split(" ");

        double total = 0;
        int count = 0;

        for (String n : nameTokens) {
            for (String d : descTokens) {
                total += SimilarityUtils.fuzzy(n, d);
                count++;
            }
        }
        return count == 0 ? 0 : total / count;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
