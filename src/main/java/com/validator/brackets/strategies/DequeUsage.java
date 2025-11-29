package com.validator.brackets.strategies;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Set;
import com.validator.brackets.BracketValidatorStrategy;

/**
 * The strategy uses ArrayDeque and Map.
 * Can be used if code readability is more important than performance.
 * This method of implementation can be better maintained and scaled.
 *
 * Time/Space complexity: O(n)
 * Performance is slower then Optimazed because of boxing/unboxing char to Character
 */
public class DequeUsage implements BracketValidatorStrategy {

    private static final Map<Character, Character> PAIRS = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
    );

    private static final Set<Character> OPENING = Set.of('(', '{', '[');

    @Override
    public boolean balanced(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {
            if (OPENING.contains(ch)) {
                stack.push(ch);
            } else if (PAIRS.containsKey(ch)) {
                if (stack.isEmpty() || stack.pop() != PAIRS.get(ch)) {
                    return false;
                }
            } else {
                return false;
            }
        }

        return stack.isEmpty();
    }

    @Override
    public String getStrategyName() {
        return "ArrayDeque with Map";
    }
}
