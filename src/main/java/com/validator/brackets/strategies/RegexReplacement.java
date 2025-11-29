package com.validator.brackets.strategies;

import java.util.regex.Pattern;
import com.validator.brackets.BracketValidatorStrategy;

/**
 * Regex-based implementation.
 * Simple but very slow (O(n²) or worse).
 *
 * Time/Space complexity: O(n²) or worse.
 */
public class RegexReplacement implements BracketValidatorStrategy {

    @Override
    public boolean balanced(String s) {
        if (s == null || s.isEmpty()) return false;

        Pattern p = Pattern.compile("\\(\\)|\\[]|\\{}");

        String prev;
        do {
            prev = s;
            s = p.matcher(s).replaceAll("");
        } while (!s.equals(prev));

        return s.isEmpty();
    }

    @Override
    public String getStrategyName() {
        return "Regex Replacement";
    }
}
