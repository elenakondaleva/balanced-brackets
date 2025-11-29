package com.validator.brackets.strategies;

import com.validator.brackets.BracketValidatorStrategy;

/**
 * Optimized array-based stack implementation.
 * Fastest general-purpose solution. Uses primitives.
 *
 * Time/Space complexity: 0(n)
 */
public class Optimized implements BracketValidatorStrategy {

    /**
     * Optimazed validation of balanced brackets
     *
     * @param s input string
     * @return true if balanced, false - else
     */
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

        char first = s.charAt(0);
        if (first == ')' || first == '}' || first == ']') {
            return false;
        }

        char last = s.charAt(len - 1);
        if (last == '(' || last == '{' || last == '[') {
            return false;
        }

        char[] stack = new char[len / 2 + 1];
        int top = -1;

        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '{' || c == '[') {
                stack[++top] = c;
            }
            else if (c == ')' || c == '}' || c == ']') {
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
            else {
                return false;
            }
        }

        return top == -1;
    }

    @Override
    public String getStrategyName() {
        return "Optimized Array Stack";
    }

}
