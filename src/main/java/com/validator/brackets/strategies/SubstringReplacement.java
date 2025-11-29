package com.validator.brackets.strategies;

import com.validator.brackets.BracketValidatorStrategy;

/**
 * String substring replacement (similar to sliding window) - repeatedly removes adjacent pairs.
 *
 * Time/Space complexity: O(n²) but without regex overhead.
 */
public class SubstringReplacement implements BracketValidatorStrategy {

    @Override
    public boolean balanced(String s) {
        if (s == null || s.isEmpty()) return false;

        String prev;
        do {
            prev = s;
            s = s.replace("()", "").replace("[]", "").replace("{}", "");
        } while (!s.equals(prev));

        return s.isEmpty();
    }

    @Override
    public String getStrategyName() {
        return "Substring Replacement";
    }
}
