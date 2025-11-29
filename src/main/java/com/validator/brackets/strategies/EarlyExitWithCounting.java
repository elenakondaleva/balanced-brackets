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
 * Early exit optimization with counting phase.
 * May work good for filtering invalid inputs quickly. For the unbalanced input data can be to many times faster.
 * Although for balanced input data has always two counts.
 *
 * Time/Space complexity: O(n) worst case, O(1) best case
 *
 */
public class EarlyExitWithCounting implements BracketValidatorStrategy {

    @Override
    public boolean balanced(String s) {
        if (s == null) {
            return false;
        }

        int len = s.length();

        if (len % 2 != 0) {
            return false;
        }

        if (len == 0) {
            return false;
        }

        int roundCount = 0;
        int curlyCount = 0;
        int squareCount = 0;

        char first = s.charAt(0);
        if (first == ')' || first == '}' || first == ']') {
            return false;
        }

        char last = s.charAt(len - 1);
        if (last == '(' || last == '{' || last == '[') {
            return false;
        }

        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            switch (c) {
                case '(': roundCount++; break;
                case ')': roundCount--; break;
                case '{': curlyCount++; break;
                case '}': curlyCount--; break;
                case '[': squareCount++; break;
                case ']': squareCount--; break;
                default:
                    throw new IllegalArgumentException("Invalid character: " + c);
            }
        }

        if (roundCount != 0 || curlyCount != 0 || squareCount != 0) {
            return false;
        }

        return balancedArrayStack(s);
    }

    private boolean balancedArrayStack(String s) {
        int len = s.length();
        char[] stack = new char[len / 2 + 1];
        int top = -1;

        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '{' || c == '[') {
                stack[++top] = c;
            } else {
                if (top < 0) {
                    return false;
                }

                char opening = stack[top--];

                boolean matches = (opening == '(' && c == ')') ||
                        (opening == '{' && c == '}') ||
                        (opening == '[' && c == ']');

                if (!matches) {
                    return false;
                }
            }
        }

        return top == -1;
    }

    @Override
    public String getStrategyName() {
        return "Early Exit with Counting";
    }
}
