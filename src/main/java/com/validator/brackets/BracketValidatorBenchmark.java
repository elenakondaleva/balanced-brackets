package com.validator.brackets;

import com.validator.brackets.strategies.DequeUsage;
import com.validator.brackets.strategies.EarlyExitWithCounting;
import com.validator.brackets.strategies.Optimized;
import com.validator.brackets.strategies.Recursion;
import com.validator.brackets.strategies.RegexReplacement;
import com.validator.brackets.strategies.SubstringReplacement;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/**
 * JMH Benchmark for Bracket Validator Strategies.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 3, time = 500, timeUnit = TimeUnit.MILLISECONDS)
@Measurement(iterations = 5, time = 500, timeUnit = TimeUnit.MILLISECONDS)
@Fork(1)
@State(Scope.Thread)
public class BracketValidatorBenchmark {

    // ========== Test Data ==========

    // Short balanced string
    private final String shortBalanced = "{[()]}";

    // Medium balanced string (20 levels deep)
    private final String mediumBalanced = generateNested(20);

    // Long balanced string (200 repetitions)
    private final String longBalanced = "{{[[(())]]}}".repeat(200);

    // Very long balanced (for slow algorithms)
    private final String veryLongBalanced = generateNested(50);

    // Unbalanced - quick rejection (odd length)
    private final String oddLength = "{[()]";

    // Unbalanced - wrong first character
    private final String wrongFirst = "){[()]}";

    // Unbalanced - wrong last character
    private final String wrongLast = "{[()]}(";

    // Unbalanced - wrong count
    private final String wrongCount = "{{[[(())]]}}((";

    // Unbalanced - wrong order (interleaved)
    private final String wrongOrder = "([)]";

    // ========== Strategy Instances ==========

    private final BracketValidatorStrategy optimized = new Optimized();
    private final BracketValidatorStrategy deque = new DequeUsage();
    private final BracketValidatorStrategy earlyExit = new EarlyExitWithCounting();
    private final BracketValidatorStrategy recursive = new Recursion();
    private final BracketValidatorStrategy regex = new RegexReplacement();
    private final BracketValidatorStrategy substring = new SubstringReplacement();

    // ========== Benchmarks: Short Balanced ==========

    @Benchmark
    public boolean optimized_shortBalanced() {
        return optimized.balanced(shortBalanced);
    }

    @Benchmark
    public boolean deque_shortBalanced() {
        return deque.balanced(shortBalanced);
    }

    @Benchmark
    public boolean earlyExit_shortBalanced() {
        return earlyExit.balanced(shortBalanced);
    }

    @Benchmark
    public boolean recursive_shortBalanced() {
        return recursive.balanced(shortBalanced);
    }

    @Benchmark
    public boolean regex_shortBalanced() {
        return regex.balanced(shortBalanced);
    }

    @Benchmark
    public boolean substring_shortBalanced() {
        return substring.balanced(shortBalanced);
    }

    // ========== Benchmarks: Medium Balanced ==========

    @Benchmark
    public boolean optimized_mediumBalanced() {
        return optimized.balanced(mediumBalanced);
    }

    @Benchmark
    public boolean deque_mediumBalanced() {
        return deque.balanced(mediumBalanced);
    }

    @Benchmark
    public boolean earlyExit_mediumBalanced() {
        return earlyExit.balanced(mediumBalanced);
    }

    @Benchmark
    public boolean recursive_mediumBalanced() {
        return recursive.balanced(mediumBalanced);
    }

    // Skip slow algorithms for medium/long tests
    // @Benchmark - commented out because too slow
    // public boolean regex_mediumBalanced() {
    //     return regex.balanced(mediumBalanced);
    // }

    // ========== Benchmarks: Long Balanced ==========

    @Benchmark
    public boolean optimized_longBalanced() {
        return optimized.balanced(longBalanced);
    }

    @Benchmark
    public boolean deque_longBalanced() {
        return deque.balanced(longBalanced);
    }

    @Benchmark
    public boolean earlyExit_longBalanced() {
        return earlyExit.balanced(longBalanced);
    }

    @Benchmark
    public boolean recursive_longBalanced() {
        return recursive.balanced(longBalanced);
    }

    // ========== Benchmarks: Quick Rejection Cases ==========

    @Benchmark
    public boolean optimized_oddLength() {
        return optimized.balanced(oddLength);
    }

    @Benchmark
    public boolean earlyExit_oddLength() {
        return earlyExit.balanced(oddLength);
    }

    @Benchmark
    public boolean optimized_wrongFirst() {
        return optimized.balanced(wrongFirst);
    }

    @Benchmark
    public boolean earlyExit_wrongFirst() {
        return earlyExit.balanced(wrongFirst);
    }

    @Benchmark
    public boolean optimized_wrongCount() {
        return optimized.balanced(wrongCount);
    }

    @Benchmark
    public boolean earlyExit_wrongCount() {
        return earlyExit.balanced(wrongCount);
    }

    @Benchmark
    public boolean optimized_wrongOrder() {
        return optimized.balanced(wrongOrder);
    }

    @Benchmark
    public boolean earlyExit_wrongOrder() {
        return earlyExit.balanced(wrongOrder);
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

    // ========== Main Method for Easy Running ==========

    /**
     * Run the benchmark from IDE or command line.
     *
     * Usage: java -cp target/classes com.brackets.BracketValidatorBenchmark
     */
    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(BracketValidatorBenchmark.class.getSimpleName())
                .forks(1)
                .build();

        new Runner(opt).run();
    }
}
