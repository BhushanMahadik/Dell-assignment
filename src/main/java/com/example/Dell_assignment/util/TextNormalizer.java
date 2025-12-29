//package com.example.Dell_assignment.util;
//
//import java.text.Normalizer;
//import java.util.Arrays;
//import java.util.Set;
//import java.util.stream.Collectors;
//
//public final class TextNormalizer {
//
//    // Minimal stopwords – safe for names & transactions
//    private static final Set<String> STOPWORDS = Set.of(
//            "the", "a", "an", "from", "to", "for", "of", "and", "or", "in", "on"
//    );
//
//    private TextNormalizer() {
//        // Utility class
//    }
//
//    /**
//     * Full normalization pipeline.
//     */
//    public static String normalize(String input) {
//        if (input == null || input.trim().isEmpty()) {
//            return "";
//        }
//
//        String text = removeAccents(input);
//        text = toLowerAlpha(text);
//        text = removeStopWords(text);
//
//        return text.trim();
//    }
//
//    /**
//     * Converts to lowercase and removes non-latin characters.
//     */
//    private static String toLowerAlpha(String text) {
//        return text.toLowerCase()
//                .replaceAll("[^\\p{L} ]", " ") // keep ALL letters (unicode-safe)
//                .replaceAll("\\s+", " ");
//    }
//
//    /**
//     * Removes accents/diacritics (é → e).
//     */
//    private static String removeAccents(String text) {
//        return Normalizer.normalize(text, Normalizer.Form.NFD)
//                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
//    }
//
//    /**
//     * Removes common stopwords.
//     */
//    private static String removeStopWords(String text) {
//        return Arrays.stream(text.split(" "))
//                .filter(token -> !STOPWORDS.contains(token))
//                .collect(Collectors.joining(" "));
//    }
//}

package com.example.Dell_assignment.util;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public final class TextNormalizer {

    private static final Set<String> STOPWORDS = Set.of(
            "the", "a", "an", "from", "to", "for", "of", "and", "or", "in", "on", "deel"
    );

    private TextNormalizer() {}

    public static String normalize(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String text = removeAccents(input);
        text = toLowerUnicode(text);
        text = removeStopWords(text);


        return text.trim();
    }

    // ✅ KEEP ALL LETTERS (Unicode-safe)
    private static String toLowerUnicode(String text) {
        return text.toLowerCase()
                .replaceAll("[^\\p{L} ]", " ")
                .replaceAll("\\s+", " ");
    }

    private static String removeAccents(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }

    private static String removeStopWords(String text) {
        return Arrays.stream(text.split(" "))
                .filter(token -> !STOPWORDS.contains(token))
                .collect(Collectors.joining(" "));
    }
}

