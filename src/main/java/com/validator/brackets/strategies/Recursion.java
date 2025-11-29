/*
 * This code is part of pirobase PIM.
 * This code is developed by the pirobase imperia gmbh.
 * Do not make any changes.
 * ++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * Copyright (C) pirobase imperia gmbh
 * All Rights Reserved.
 * ++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */
package com.validator.brackets.strategies;

import com.validator.brackets.BracketValidatorStrategy;

/**
 * Slow strategy. Intuitively understandable. Can be used for comparison with other strategies.
 *
 * Time/Space complexity: O(n) call stack + O(n) array.
 */
public class Recursion implements BracketValidatorStrategy {

    @Override
    public boolean balanced(String s) {
        if (s == null || s.isEmpty()) return false;
        return isBalancedRecursiveHelper(s);
    }

    private boolean isBalancedRecursiveHelper(String s) {
        if (s.isEmpty()) return true;

        String reduced = s
                .replace("()", "")
                .replace("[]", "")
                .replace("{}", "");

        if (reduced.equals(s)) return false;

        return isBalancedRecursiveHelper(reduced);
    }

    @Override
    public String getStrategyName() {
        return "Recursion Direct";
    }
}
