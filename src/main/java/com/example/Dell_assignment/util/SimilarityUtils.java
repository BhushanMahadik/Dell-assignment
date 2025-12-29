//package com.example.Dell_assignment.util;
//
//import org.apache.commons.text.similarity.JaroWinklerSimilarity;
//
//public final class SimilarityUtils {
//
//    private static final JaroWinklerSimilarity JW =
//            new JaroWinklerSimilarity();
//
//    private SimilarityUtils() {
//        // utility class
//    }
//
//    /**
//     * Returns similarity score between 0.0 and 1.0
//     */
//    public static double fuzzy(String a, String b) {
//        if (a == null || b == null || a.isBlank() || b.isBlank()) {
//            return 0.0;
//        }
//        return JW.apply(a, b);
//    }
//}


package com.example.Dell_assignment.util;

import org.apache.commons.text.similarity.JaroWinklerSimilarity;

public final class SimilarityUtils {

    private static final JaroWinklerSimilarity JW =
            new JaroWinklerSimilarity();

    private SimilarityUtils() {}

    public static double fuzzy(String a, String b) {
        if (a == null || b == null || a.isBlank() || b.isBlank()) {
            return 0.0;
        }
        return JW.apply(a, b);
    }
}

