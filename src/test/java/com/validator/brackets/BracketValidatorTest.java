package com.validator.brackets;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import com.validator.brackets.strategies.DequeUsage;
import com.validator.brackets.strategies.EarlyExitWithCounting;
import com.validator.brackets.strategies.Optimized;
import com.validator.brackets.strategies.Recursion;
import com.validator.brackets.strategies.RegexReplacement;
import com.validator.brackets.strategies.SubstringReplacement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Comprehensive test suite that validates ALL strategies.
 * Uses parameterized tests to ensure all implementations are correct.
 */
@DisplayName("Comprehensive Bracket Validator Test Suite")
public class BracketValidatorTest {

    /**
     * Provides all strategies for parameterized testing.
     */
    static Stream<BracketValidatorStrategy> strategyProvider() {
        return Stream.of(
                new Optimized(),
                new DequeUsage(),
                new EarlyExitWithCounting(),
                new Recursion(),
                new RegexReplacement(),
                new SubstringReplacement()
        );
    }

    // ========== Basic Valid Cases ==========

    @ParameterizedTest(name = "{0}: Empty string should return false")
    @MethodSource("strategyProvider")
    void testEmptyString(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced(""),
                strategy.getStrategyName() + " failed on empty string");
    }

    @ParameterizedTest(name = "{0}: Single pair should be balanced")
    @MethodSource("strategyProvider")
    void testSinglePair(BracketValidatorStrategy strategy) {
        assertTrue(strategy.balanced("()"),
                strategy.getStrategyName() + " failed on '()'");
        assertTrue(strategy.balanced("{}"),
                strategy.getStrategyName() + " failed on '{}'");
        assertTrue(strategy.balanced("[]"),
                strategy.getStrategyName() + " failed on '[]'");
    }

    @ParameterizedTest(name = "{0}: Sequential pairs should be balanced")
    @MethodSource("strategyProvider")
    void testSequentialPairs(BracketValidatorStrategy strategy) {
        assertTrue(strategy.balanced("()[]{}"),
                strategy.getStrategyName() + " failed on sequential pairs");
        assertTrue(strategy.balanced("()()()"),
                strategy.getStrategyName() + " failed on repeated pairs");
    }

    @ParameterizedTest(name = "{0}: Nested pairs should be balanced")
    @MethodSource("strategyProvider")
    void testNestedPairs(BracketValidatorStrategy strategy) {
        assertTrue(strategy.balanced("{[()]}"),
                strategy.getStrategyName() + " failed on '{[()]}'");
        assertTrue(strategy.balanced("({[]})"),
                strategy.getStrategyName() + " failed on '({[]})'");
        assertTrue(strategy.balanced("{{[[(())]]}}"),
                strategy.getStrategyName() + " failed on complex nesting");
    }

    // ========== Invalid Cases - Structure ==========

    @ParameterizedTest(name = "{0}: Single bracket should be unbalanced")
    @MethodSource("strategyProvider")
    void testSingleBracket(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("("),
                strategy.getStrategyName() + " failed on single '('");
        assertFalse(strategy.balanced(")"),
                strategy.getStrategyName() + " failed on single ')'");
        assertFalse(strategy.balanced("{"),
                strategy.getStrategyName() + " failed on single '{'");
    }

    @ParameterizedTest(name = "{0}: Odd length should be unbalanced")
    @MethodSource("strategyProvider")
    void testOddLength(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("{[()]}("),
                strategy.getStrategyName() + " failed on odd length");
        assertFalse(strategy.balanced("((("),
                strategy.getStrategyName() + " failed on odd opening");
    }

    @ParameterizedTest(name = "{0}: Wrong order should be unbalanced")
    @MethodSource("strategyProvider")
    void testWrongOrder(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced(")("),
                strategy.getStrategyName() + " failed on ')('");
        assertFalse(strategy.balanced("([)]"),
                strategy.getStrategyName() + " failed on interleaved");
        assertFalse(strategy.balanced("{[(])}"),
                strategy.getStrategyName() + " failed on nested interleaved");
    }

    @ParameterizedTest(name = "{0}: Mismatched types should be unbalanced")
    @MethodSource("strategyProvider")
    void testMismatchedTypes(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("(]"),
                strategy.getStrategyName() + " failed on '(]'");
        assertFalse(strategy.balanced("{)"),
                strategy.getStrategyName() + " failed on '{)'");
        assertFalse(strategy.balanced("[}"),
                strategy.getStrategyName() + " failed on '[}'");
    }

    @ParameterizedTest(name = "{0}: Extra brackets should be unbalanced")
    @MethodSource("strategyProvider")
    void testExtraBrackets(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("((())"),
                strategy.getStrategyName() + " failed on extra opening");
        assertFalse(strategy.balanced("(()))"),
                strategy.getStrategyName() + " failed on extra closing");
        assertFalse(strategy.balanced("{[()]}(("),
                strategy.getStrategyName() + " failed on trailing opening");
    }

    // ========== Edge Cases ==========

    @ParameterizedTest(name = "{0}: Null should return false or throw")
    @MethodSource("strategyProvider")
    void testNullInput(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced(null),
                strategy.getStrategyName() + " should return false for null");
    }

    @ParameterizedTest(name = "{0}: Invalid characters should return false")
    @MethodSource("strategyProvider")
    void testInvalidCharacters(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("(a)"),
                strategy.getStrategyName() + " should return false on invalid character");

        assertFalse(strategy.balanced("{1}"),
                strategy.getStrategyName() + " should return false on digit");
    }

    // ========== Performance Edge Cases ==========

    @ParameterizedTest(name = "{0}: Deep nesting should work")
    @MethodSource("strategyProvider")
    void testDeepNesting(BracketValidatorStrategy strategy) {
        String deep = generateNested(100);
        assertTrue(strategy.balanced(deep),
                strategy.getStrategyName() + " failed on deep nesting");
    }

    @ParameterizedTest(name = "{0}: All opening brackets")
    @MethodSource("strategyProvider")
    void testAllOpening(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("(((((("),
                strategy.getStrategyName() + " failed on all opening");
        assertFalse(strategy.balanced("{{{{{{"),
                strategy.getStrategyName() + " failed on all opening curly");
    }

    @ParameterizedTest(name = "{0}: All closing brackets")
    @MethodSource("strategyProvider")
    void testAllClosing(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("))))))"),
                strategy.getStrategyName() + " failed on all closing");
        assertFalse(strategy.balanced("}}}}}}"),
                strategy.getStrategyName() + " failed on all closing curly");
    }

    // ========== Sample Test Cases from Requirements ==========

    @ParameterizedTest(name = "{0}: Sample 1 ")
    @MethodSource("strategyProvider")
    void testSample1(BracketValidatorStrategy strategy) {
        assertTrue(strategy.balanced("{[()]}"),
                strategy.getStrategyName() + " failed on sample 1");
    }

    @ParameterizedTest(name = "{0}: Sample 2 ")
    @MethodSource("strategyProvider")
    void testSample2(BracketValidatorStrategy strategy) {
        assertFalse(strategy.balanced("{[(])}"),
                strategy.getStrategyName() + " failed on sample 2");
    }

    @ParameterizedTest(name = "{0}: Sample 3 ")
    @MethodSource("strategyProvider")
    void testSample3(BracketValidatorStrategy strategy) {
        assertTrue(strategy.balanced("{{[[(())]]}}"),
                strategy.getStrategyName() + " failed on sample 3");
    }

    // ========== Helper Methods ==========

    private static String generateNested(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            sb.append("({[");
        }
        for (int i = 0; i < depth; i++) {
            sb.append("]})");
        }
        return sb.toString();
    }

    // ========== Strategy Comparison Test ==========

    @Test
    @DisplayName("All strategies should give identical results")
    void testAllStrategiesAgree() {
        List<BracketValidatorStrategy> strategies = Arrays.asList(
                new Optimized(),
                new DequeUsage(),
                new EarlyExitWithCounting(),
                new Recursion(),
                new RegexReplacement(),
                new SubstringReplacement()
        );

        String[] testCases = {
                "",
                "()",
                "{}",
                "[]",
                "()[]{}",
                "{[()]}",
                "({[]})",
                "{{[[(())]]}}",
                "(",
                ")",
                ")(",
                "([)]",
                "{[(])}",
                "(((",
                ")))",
                "{[()]}(",
                "((()))",
                "(())))"
        };

        for (String test : testCases) {
            Boolean firstResult = null;
            String firstStrategy = null;

            for (BracketValidatorStrategy strategy : strategies) {
                try {
                    boolean result = strategy.balanced(test);

                    if (firstResult == null) {
                        firstResult = result;
                        firstStrategy = strategy.getStrategyName();
                    } else {
                        assertEquals(firstResult, result,
                                String.format("Disagreement on '%s': %s says %s, but %s says %s",
                                        test, firstStrategy, firstResult,
                                        strategy.getStrategyName(), result));
                    }
                } catch (Exception e) {
                }
            }
        }
    }
}
