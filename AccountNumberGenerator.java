package firstbank;

import java.util.HashMap;
import java.util.Map;

/**
 * AccountNumberGenerator.java
 * Generates account numbers in the format BRANCHCODE-YYYY-xxxxxx.
 * Each branch+year combination has its own sequential counter.
 * The counter is in-memory only (no DB required for coursework purposes).
 * To persist across restarts you would load/save the map from the database.
 */
public class AccountNumberGenerator {

    // Key = "KLA-2026", Value = last used counter
    private static final Map<String, Integer> counters = new HashMap<>();

    public static String generate(String branchCode, int year) {
        String key = branchCode + "-" + year;
        int next = counters.getOrDefault(key, 0) + 1;
        counters.put(key, next);
        // Format counter as 6-digit zero-padded number
        return String.format("%s-%d-%06d", branchCode, year, next);
    }
}