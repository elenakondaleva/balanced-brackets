# Balanced Brackets Validator

A Java implementation to validate whether a sequence of brackets is balanced.

## Description

This project provides a solution to determine if a string containing brackets is balanced. A bracket is considered to be any one of the following characters: `(`, `)`, `{`, `}`, `[`, or `]`.

### Rules for Balanced Brackets

A sequence of brackets is **balanced** if:

1. **It contains no unmatched brackets**
    - Every opening bracket has a corresponding closing bracket
    - Every closing bracket has a corresponding opening bracket

2. **The subset of brackets enclosed within matched pairs is also balanced**
    - Brackets must be properly nested
    - For example, `{[(])}` is not balanced because the brackets between `{` and `}` are not properly matched

### Valid Bracket Pairs

- Round brackets: `()`
- Curly braces: `{}`
- Square brackets: `[]`

## Examples

| Input | Output | Explanation |
|-------|--------|-------------|
| `{[()]}` | `true` | All brackets are properly matched and nested |
| `{[(])}` | `false` | The square bracket `[` is matched with `)` instead of `]` |
| `{{[[(())]]}}` | `true` | All brackets are properly matched and nested |
| `()[]{}` | `true` | Multiple consecutive matched pairs |
| `[(])` | `false` | Improper interleaving of brackets |

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Building the Project

To build the project, run:

```bash
mvn clean install
```

This will:
1. Compile the source code
2. Run all unit tests
3. Package the application into a JAR file

## Running Tests

To run only the tests:

```bash
mvn test
```

### Run Benchmarks

```bash
# Build benchmark JAR
mvn clean package

# Run all benchmarks (~5-10 minutes)
java -jar target/balanced-brackets-benchmarks.jar

# Run specific benchmark
java -jar target/balanced-brackets-benchmarks.jar ".*shortBalanced.*"

```

## Performance Results

### Benchmark Results (JMH)

**Test Environment:** Java 21, Maven 3.8.7

#### Short Input (`{[()]}`)

| Strategy | Time (ns) | Relative |
|----------|-----------|----------|
| Optimized | 9.97 | 1.0x ⚡⚡⚡ |
| EarlyExit | 15.71 | 1.6x ⚡⚡ |
| Deque | 28.31 | 2.8x ⚡ |
| Recursive | 29.13 | 2.9x ⚡ |
| Substring | 29.33 | 2.9x ⚡ |
| Regex | 346.46 | 34.7x  |

#### Medium Input (20 levels nesting)

| Strategy | Time (ns) | Relative |
|----------|-----------|----------|
| Optimized | 176.86 | 1.0x ⚡⚡⚡ |
| EarlyExit | 222.60 | 1.3x ⚡⚡ |
| Deque | 682.36 | 3.9x ⚡ |
| Recursive | 1,601.40 | 9.1x  |

#### Long Input (200 repetitions)

| Strategy | Time (ns) | Relative |
|----------|-----------|----------|
| Optimized | 3,189 | 1.0x ⚡⚡⚡ |
| EarlyExit | 4,928 | 1.5x ⚡⚡ |
| Deque | 9,801 | 3.1x ⚡ |
| Recursive | 10,699 | 3.4x  |

#### Invalid Input Rejection

| Test Case | Optimized | EarlyExit | Winner |
|-----------|-----------|-----------|--------|
| Odd length | 0.388 ns | 0.379 ns | Tie ⚡⚡⚡ |
| Wrong first | 0.388 ns | 0.378 ns | Tie ⚡⚡⚡ |
| Wrong count | 0.379 ns | 0.381 ns | Tie ⚡⚡⚡ |
| Wrong order | **0.384 ns** | 11.367 ns | **Optimized** (30x faster!) ⚡⚡⚡ |

**Key Findings:**
- ✅ **Optimized** is the fastest in almost all scenarios
- ✅ **EarlyExit** excels at rejecting invalid counts
- ✅ **Deque** offers the best code readability (only 2-3x slower)
- ❌ **Regex/Substring** are 15-35x slower (avoid in production)

---

## Usage


### Method Signature

```java
public boolean balanced(String s);
```

**Parameters:**
- `s` - A string containing only bracket characters: `(`, `)`, `{`, `}`, `[`, `]`

**Returns:**
- `true` if the brackets are balanced
- `false` if the brackets are not balanced or if the input is null or contains invalid characters

---

## Algorithm Details

### 1. Optimized (Recommended for Production)

**Approach:** Array-based stack with primitive types

**Optimizations:**
- Early exit on odd length
- Early exit on invalid first/last character
- No boxing/unboxing overhead

**When to use:** Production code where performance matters

---

### 2. DequeUsage (Recommended for Readability)

**Approach:** ArrayDeque with HashMap for matching

**Advantages:**
- Clean, self-documenting code
- Easy to extend (add new bracket types)
- Uses standard Java collections, modern Java idioms

**When to use:** Code maintainability is more important than maximum speed

---

### 3. EarlyExitWithCounting

**Approach:** Two-pass algorithm with counting

**Advantages:**
- Instant rejection of wrong counts
- Good for filtering bad inputs, most of invalid inputs rejected after first pass
---

### 4. Recursion (Intuitive)

**Approach:** Recursive function with stack parameter

**Disadvantages:**
- Function call overhead
- 3-9x slower than iterative
- Risk of stack overflow on deep nesting

---

### 5. RegexReplacement (Demonstration Only)

**Disadvantages:**
- O(n²) time complexity, slower on short inputs
- Creates many intermediate strings

---

### 6. SubstringReplacement (Demonstration Only)

**Approach:** Similar to regex using String.replace()

**Disadvantages:**
- O(n²) time complexity

---

## Recommendations

### For Production Code

✅ **Use Optimized**
- Fastest in all scenarios
- Minimal memory overhead
- Better performance

---

## Test Coverage

The project includes comprehensive unit tests covering:

- ✅ Sample inputs from the problem statement
- ✅ Empty strings
- ✅ Single brackets (opening and closing)
- ✅ Simple matched pairs
- ✅ Multiple consecutive pairs
- ✅ Nested brackets
- ✅ Mismatched bracket types
- ✅ Unbalanced brackets (too many opening/closing)
- ✅ Wrong order brackets
- ✅ Complex balanced and unbalanced expressions
- ✅ Interleaved brackets
- ✅ Long strings with deep nesting
- ✅ Invalid input (null and invalid characters)
- ✅ Edge cases

### Project Configuration

**Java Version:** 11 or higher  
**Build Tool:** Maven 3.6 or higher
**Testing Framework:** JUnit 5.10.0  
**Benchmarking Framework:** JMH 1.37
