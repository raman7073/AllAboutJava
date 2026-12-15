package com.raman.aihelp.corejava.chaptertwo;

public final class ConfigurableIntegerCache {

    private static final int MAX_CACHE_SIZE = 1_000_000;

    private final int low;
    private final int high;

    private final CachedInteger[] cache;

    public static final class CachedInteger {

        private final int value;

        private CachedInteger(int value) {
            // TODO 1: Initialize the immutable numeric value.
            this.value = value;
        }

        public int intValue() {
            // TODO 2: Return the stored numeric value.
            return this.value;
        }
    }

    public ConfigurableIntegerCache(int low, int high) {

        // TODO 3: Validate the relationship between low and high.
        if (high < low) {
            throw new IllegalArgumentException("high must be >= low");
        }

        // TODO 4: Calculate the inclusive cache size without overflow.
        long sizeLong = (long) high - (long) low + 1;

        // TODO 5: Reject a cache size exceeding MAX_CACHE_SIZE.
        if (sizeLong > MAX_CACHE_SIZE) {
            throw new IllegalArgumentException(
                    "Cache size " + sizeLong + " exceeds maximum of " + MAX_CACHE_SIZE);
        }

        int size = (int) sizeLong;

        // TODO 6: Initialize the immutable boundaries.
        this.low = low;
        this.high = high;

        // TODO 7: Allocate the cache array.
        this.cache = new CachedInteger[size];

        // TODO 8: Populate the cache with immutable wrapper objects.
        for (int i = 0; i < size; i++) {
            this.cache[i] = new CachedInteger(low + i);
        }
    }

    public CachedInteger valueOf(int value) {

        // TODO 9 & 10: Check cache and return cached object if present.
        if (isCached(value)) {
            int index = value - this.low;
            return this.cache[index];
        }

        // TODO 11: Return a new wrapper for an uncached value.
        return new CachedInteger(value);
    }

    public int size() {
        // TODO 12: Return the number of cached entries.
        return this.cache.length;
    }

    public boolean isCached(int value) {
        // TODO 13: Determine whether a numeric value is cached.
        return value >= this.low && value <= this.high;
    }

    public int getLow() {
        // TODO 14: Return the lower boundary.
        return this.low;
    }

    public int getHigh() {
        // TODO 15: Return the upper boundary.
        return this.high;
    }

    public static void main(String[] args) {

    }
}

/*
| Variable | Your prediction | Reason                    |
|---       |---              |---                        |
| `a`      | 0               | overflow and wrap         |
| `b`      | 0               | overflow and wrap         |         |
| `c`      | 4294967296      | high typecasted to long   |
| `d`      | 0               | overflow and wrap         |


5 Part A
Test 1
| Output | Prediction |
|---|---    |
| A | true  |
| B | false |
| C | 5     |
| D | 20    |
| E | 21    |

Test 2

| Output | Prediction |
|---|---|
| A | true  |
| B | false |
| C | true  |
| D | false |

Test 3
| Output | Prediction |
|---|---|
| A | false |
| B | true |
| C | true |
| D | true |
| E | false |
| F | 11 |

----------------------------------------------------

| Test | Low | High | Result | Cache size |
|---   |---: | ---: |---     |    ---:    |
| 1    | -128 | 127 | 256    |
| 2    | 0    | 0    |  IllegalArgumentException.|
| 3    | 100  | 50  | IllegalArgumentException.
| 4    | -100 | -50 | 51               |
| 5    | 0    | 999999 | 1000000|
| 6    | 0 | 1000000 | 1000001 |
| 7 | `Integer.MIN_VALUE` | `Integer.MAX_VALUE` | ? | ? |
| 8 | `Integer.MAX_VALUE` | `Integer.MAX_VALUE` | ? | ? |
| 9 | `Integer.MIN_VALUE` | `Integer.MIN_VALUE` | ? | ? |
| 10 | -500000 | 499999 | ? | ? |



Question 0 — Arithmetic safety
Why is the following calculation potentially unsafe?
int size = high - low + 1;

But this calculation is safe in your implementation?
if (isCached(value)) {
    int index = value - this.low;
    return this.cache[index];
}

What mathematical guarantee prevents overflow in the second calculation?



Ans : Given:


low <= value <= high

1 <= cache.length <= 1_000_000 (where cache.length = high - low + 1)

Therefore:

Minimum possible value - low: 0 (when value == low)

Maximum possible value - low: cache.length - 1 (at most 999_999, when value == high)

Can value - low exceed Integer.MAX_VALUE?

No.

Why?

Because isCached(value) guarantees value <= high, and the constructor guarantees high - low <= MAX_CACHE_SIZE - 1 (999_999).

Therefore, 0 <= value - low <= 999_999 < Integer.MAX_VALUE (2,147,483,647). Since the true mathematical result always fits inside a 32-bit signed int,
two's-complement subtraction cannot overflow—even when low is negative and value is positive (for example, 499_999 - (-500_000) = 999_999).


Question 1 — Static versus instance fields
Difficulty: Intermediate

In Exercise 1, our fixed cache used:
private static final MyInteger[] CACHE;

In Exercise 4, your configurable cache uses:
private final CachedInteger[] cache;

Consider two independent cache instances:
var cache1 = new ConfigurableIntegerCache(-2, 2);

var cache2 = new ConfigurableIntegerCache(10, 13);

Expected memory structure
cache1                       cache2
  │                            │
  ├── low = -2                 ├── low = 10
  ├── high = 2                 ├── high = 13
  │                            │
  ▼                            ▼
Array A                      Array B
┌─────┬─────┐               ┌─────┬─────┐
│  0  │ -2  │               │  0  │ 10  │
│  1  │ -1  │               │  1  │ 11  │
│  2  │  0  │               │  2  │ 12  │
│  3  │  1  │               │  3  │ 13  │
│  4  │  2  │               └─────┴─────┘
└─────┴─────┘

Answer:
- Why should the array belong to each instance rather than the class?
Because each ConfigurableIntegerCache instance has its own independent range (low to high) and length (cache1 holds 5 elements from -2 to 2; cache2 holds 4 elements from 10 to 13). Since the cached data is per-instance state,
each object must own its own array.
- If we redesigned it as a shared static array, what problems could arise?
   State corruption / overwriting: Constructing cache2 would overwrite the shared array that cache1 depends on.

   Wrong values returned: After cache2 is created, cache1.valueOf(-2) computes index = -2 - (-2) = 0 and reads cache[0], returning 10 instead of -2.

   ArrayIndexOutOfBoundsException: cache1.valueOf(2) computes index = 2 - (-2) = 4, which crashes because cache2's array only has length 4 (0..3).

   Thread-safety issues: Two threads constructing caches at the same time would race to overwrite the same static reference.
- Why is MAX_CACHE_SIZE appropriately declared static final?
  final: Ensures the upper limit (1_000_000) can never be reassigned, protecting the class's memory and overflow invariants.

  static: The limit is a class-wide constant shared identically by all instances—it does not vary per object. Declaring
  it static stores a single copy in the class rather than duplicating it inside every instance.

- Should low and high also be static? Why?
  No—they must be instance fields. Each cache instance is configured with its own boundaries (-2..2 vs. 10..13). If low and high were static, creating cache2 would overwrite cache1's boundaries,
  making independent caches impossible.




Question 2 — Static nested class
Difficulty: Intermediate | Interview priority: High

Your implementation contains:
public static final class CachedInteger {

    private final int value;

    private CachedInteger(int value) {
        this.value = value;
    }

    public int intValue() {
        return this.value;
    }
}

Why is CachedInteger declared static even though the cache array is not static?

Consider these two designs:
// Design A
class ConfigurableIntegerCache {

    static class CachedInteger {
        private int value;
    }
}

// Design B
class ConfigurableIntegerCache {

    class CachedInteger {
        private int value;
    }
}

Question	                                                                   Your answer
Does Design A require an enclosing object to create a wrapper?	?   No
Does Design B require an enclosing object to create a wrapper?	?   Yes
Can a Design A wrapper directly access an outer instance field without an outer reference?	? No
Can a Design B wrapper directly access an outer instance field?	? Yes
Which design is appropriate for our cache?	?   Design A (static nested class)


Explain your reasoning from the perspective of object ownership, dependencies and memory.

Answer :
CachedInteger is declared static because it is just a standalone immutable value holder
(value)—it does not need access to low, high, or cache of the enclosing ConfigurableIntegerCache instance.

Reasoning
Object ownership: A CachedInteger represents a plain numeric value, not a stateful component tied to a specific cache.
Making it static decouples the wrapper's lifecycle from the enclosing ConfigurableIntegerCache instance—even if the cache itself is discarded,
a CachedInteger object can still live on independently.

Dependencies: CachedInteger never reads low, high, or cache.
A non-static inner class (Design B) gives it implicit access to all outer instance fields,
creating an unnecessary coupling and violating the principle of least privilege.

Memory: In Design B (non-static inner class), the Java compiler silently injects a hidden synthetic field
(this$0) into every single CachedInteger instance pointing back to the enclosing ConfigurableIntegerCache.

Per-object overhead: For a cache of 1,000,000 entries, that hidden reference wastes ~4–8 MB of extra heap memory for nothing.

Memory leak risk: If any caller holds onto just one CachedInteger object (even an uncached one returned by valueOf()),
its hidden this$0 reference keeps the entire ConfigurableIntegerCache—and
its entire 1,000,000-element array—alive and prevents garbage collection.
Design A avoids both problems completely.



Question 3 — Final reference versus immutability
Difficulty: Intermediate | Interview priority: High

Given:
private final CachedInteger[] cache;

Suppose the following statements are written inside an ordinary instance method of the enclosing class.
// A
cache = new CachedInteger[10];

// B
cache[0] = new CachedInteger(500);

// C
cache[0] = null;

Predict whether each statement compiles.
Statement	Compiles?	Reason
A	         No	        cache is a final reference, so it cannot be reassigned to a new array after the constructor initializes it.
B	         Yes	    final only freezes the reference to the array, not the array's contents. Elements inside a Java array are always mutable.
C            Yes        Same reason—setting an element to null mutates the array's contents without reassigning the cache reference itself.


Follow-up
Does declaring the cache array final make the entire cache immutable?
No. In Java, final on an object or array reference only prevents reassigning the variable itself. It does not make the referenced array or its elements immutable.

What properties of your implementation prevent callers from modifying the cached objects or replacing array elements?

  Strict encapsulation of the array: cache is declared private and no method ever returns a reference to the array itself. Because callers never get a handle to cache,
  they cannot execute cache[i] = ....

  No mutator methods: After the constructor populates the array, no method inside ConfigurableIntegerCache writes to cache[i].

  Immutability of CachedInteger:

     value is private final with no setter, so a cached object's numeric value can never change.

     CachedInteger is final, so callers cannot subclass it to add mutable state or override intValue().

     The constructor is private, restricting object creation strictly to ConfigurableIntegerCache.

     Immutability of the cache configuration: ConfigurableIntegerCache is declared final (preventing subclassing),
     and low and high are private final, guaranteeing the cache boundaries never change after construction.


Question 4 — Defensive validation order
Difficulty: Intermediate

Your constructor follows this sequence:
1. Validate boundaries
          │
          ▼
2. Calculate size using long
          │
          ▼
3. Validate maximum cache size
          │
          ▼
4. Narrow size to int
          │
          ▼
5. Allocate array
          │
          ▼
6. Populate array

Explain why this order matters.

Answer :
The constructor's order follows the fail-fast principle: every step establishes a mathematical or safety guarantee that the next step depends on.

Step 1 → 2: Validating high >= low guarantees sizeLong is at least 1.

Step 2 → 3: Computing in long prevents overflow so the MAX_CACHE_SIZE check sees the true size.

Step 3 → 4: Confirming sizeLong <= 1_000_000 proves the narrowing cast to int cannot lose bits or flip signs.

Step 4 → 5 & 6: Allocating and populating only happen once the inputs are proven valid and memory-safe.

Consider an alternative:
long sizeLong = (long) high - low + 1;

int size = (int) sizeLong;

this.cache = new CachedInteger[size];

if (sizeLong > MAX_CACHE_SIZE) {
    throw new IllegalArgumentException();
}

What could go wrong?

Discuss arithmetic correctness, memory consumption, exception behavior and unnecessary work
Ans :

1. Arithmetic correctness
Narrowing sizeLong to int before checking MAX_CACHE_SIZE causes silent bit truncation whenever sizeLong exceeds Integer.MAX_VALUE:

low = 0, high = Integer.MAX_VALUE → sizeLong = 2,147,483,648L → (int) sizeLong wraps to -2,147,483,648.

low = Integer.MIN_VALUE, high = Integer.MAX_VALUE → sizeLong = 4,294,967,296L → (int) sizeLong wraps to 0.

2. Memory consumption
If sizeLong fits in a positive int but exceeds MAX_CACHE_SIZE (for example, low = 0, high = 500_000_000),
the constructor tries to allocate a 500-million-element array (~2 GB to 4 GB of contiguous heap memory) before rejecting the input.
A single bad call can starve the JVM of memory or crash the application.

3. Exception behavior
Instead of reliably throwing IllegalArgumentException for every invalid range, the constructor throws the wrong exception or error depending on the input:

NegativeArraySizeException when high < low (e.g., low = 100, high = 50 gives size = -49) or when sizeLong wraps to a negative int (e.g., 0 to Integer.MAX_VALUE).

OutOfMemoryError when size is a large positive int that exceeds available heap.

Callers catching IllegalArgumentException will miss both of these.

4. Unnecessary work
Even when the JVM has enough heap to survive an oversized allocation (say, size = 10_000_000),
it wastes CPU cycles allocating and zero-filling a 10-million-slot array—creating immediate
garbage-collection pressure—only to throw IllegalArgumentException on the very next line and throw the array away.




Q5
Question 5 — Memory trade-offs
Difficulty: Intermediate–Advanced

Consider two configurations:
Property	Cache A	Cache B
Lower boundary	-128	-128
Upper boundary	127	999871
Cache entries	256	1,000,000
Application's requested values	0–100	0–100


Assume the application makes ten million valueOf() calls, exclusively for values between 0 and 100.

Complete this comparison:
Property	Cache A	Cache B
Initialization time	?	?
Persistent memory consumption	?	?
Lookup time complexity	?	?
Cache hit rate	?	?
Wrapper objects created during initialization	?	?
New wrapper objects created during retrieval	?	?


Which configuration would you choose and why?
Senior-level follow-up
Is increasing the cache size always a performance optimization?

Under what workload would Cache B become beneficial?

Answer:
Comparison TablePropertyCache A (-128..127)Cache B (-128..999,871)Initialization timeNegligible
(microseconds; 256 allocations)Noticeable (tens of milliseconds; 1,000,000 allocations)
Persistent memory consumption~5 KB (array + 256 wrapper objects)~20–24 MB (4 MB array + 1,000,000 wrapper objects at ~16–20 bytes each)
Lookup time complexity$O(1)$$O(1)$Cache hit rate100% (all 0–100 values are in range)100% (all 0–100 values are in range)
Wrapper objects created during initialization2561,000,000New wrapper objects created during retrieval00Which configuration to choose and whyChoose Cache A.
Both caches achieve a 100% hit rate, $O(1)$ lookup, and 0 runtime allocations for the 0–100 workload. Cache B gives you zero runtime benefit while wasting ~20+ MB of
heap memory permanently on 999,899 objects that are never touched, plus slower startup and heavier GC scanning overhead.
Senior-level follow-up
Is increasing the cache size always a performance optimization?
No. Beyond the obvious heap waste, an oversized cache can actively hurt performance:Worse CPU cache locality: A 256-element array fits comfortably inside the CPU's L1/L2 cache (~1 KB of references).
A 1,000,000-element array (~4 MB) spills out into L3 or main RAM, increasing cache misses if accesses are spread across the range.GC overhead: 1,000,000 long-lived objects get promoted to the Old Generation,
increasing heap footprint and the cost of full/mixed GC marking phases.Slower startup: Pre-allocating and populating a million objects adds latency during initialization.Under what workload would Cache B become beneficial?
Cache B pays off when:Values are frequently requested across the wider range (e.g., 128 to 999,871), such as IDs, counters, prices, or status/metric buckets that repeat heavily.The workload is long-lived and high-throughput,
so the saved runtime allocations (avoiding millions of short-lived
CachedInteger objects and reducing Young-Gen GC pauses) outweigh the one-time startup cost and ~20 MB of permanent heap.




Question 6 — Invariant formulation
Difficulty: Advanced | Your priority improvement area

This question is particularly important because you have consistently implemented correct algorithms but occasionally struggled to express their invariants precisely.

Consider:
for (int i = 0; i < size; i++) {
    this.cache[i] = new CachedInteger(low + i);
}

State before iteration i = 3
low = -2
high = 2

Index       0       1       2       3       4
         ┌───────┬───────┬───────┬───────┬───────┐
cache    │  -2   │  -1   │   0   │ null  │ null  │
         └───────┴───────┴───────┴───────┴───────┘
                                     ▲
                                     i

         ◄── Processed prefix ──►

Use this example to derive general invariants, not just statements about this particular input.
Complete the following
1. Boundary invariant:

After successful construction, low and high satisfy ...


2. Size invariant:

The cache array length is exactly ...


3. Population loop invariant:

Before iteration i, for every index j such that
0 <= j < i, ...


4. Final cache invariant:

After successful construction, for every valid index j,
cache[j] ...


5. Retrieval invariant:

For every value v satisfying low <= v <= high,
valueOf(v) returns ...


6. Identity invariant:

For any two calls to valueOf(v) on the same cache
instance, if v is within the configured range, ...

Correctness proof challenge
For the population loop, explain:
Proof stage	Your explanation
Initialization	Why does the invariant hold before the first iteration?
Maintenance	Why does processing index i preserve the invariant?
Termination	Why does the invariant establish correctness when the loop finishes?


This is the same correctness-proof technique that we will use for binary search, greedy algorithms, heaps and sliding windows.



Answer:

1. Boundary invariant :After successful construction, low and high satisfy:low <= high and 1 <= (long) high - (long) low + 1 <= MAX_CACHE_SIZE.
2. Size invariant : The cache array length is exactly:cache.length == (int) ((long) high - (long) low + 1), with 1 <= cache.length <= MAX_CACHE_SIZE.
3. Population loop invariant: Before iteration i (where 0 <= i <= size), for every index j such that 0 <= j < i, cache[j] is non-null and cache[j].
   intValue() == low + j (while for i <= j < size, cache[j] is still null).
4. Final cache invariant : After successful construction, for every valid index j (0 <= j < cache.length), cache[j] is non-null and cache[j].intValue() == low + j.
5. Retrieval invariant: For every value v satisfying low <= v <= high, valueOf(v) returns cache[v - low], which is non-null and satisfies valueOf(v).intValue() == v.
6. Identity invariant: For any two calls to valueOf(v) on the same cache instance, if v is within the configured range (low <= v <= high),
   both calls return the exact same object reference (cache.valueOf(v) == cache.valueOf(v) is true).
 Correctness proof challenge:
 Proof stage                             Explanation
 Initialization                            Before the first iteration (i = 0), the processed prefix 0 <= j < 0 is empty.
                                           The invariant holds vacuously (there are no indices j in the prefix that could violate it),
                                           and all array slots 0 <= j < size are initialized to null.
 Maintenance                               Assume the invariant holds before iteration i (0 <= i < size), so cache[j].intValue() == low + j for all 0 <= j < i.
                                           The loop body sets cache[i] = new CachedInteger(low + i) without modifying any earlier slot 0 <= j < i.
                                           When i increments to i + 1, the property now holds for all 0 <= j < i + 1, preserving the invariant.
 Termination                               The loop terminates when i == size (cache.length).
                                           Substituting i = size into the loop invariant yields: for every j such that 0 <= j < size, cache[j] is non-null and cache[j].intValue() == low + j.
                                           This directly proves the Final cache invariant.

Question 7 — Complete complexity analysis
Let:
- k = number of cached entries.
- q = total number of valueOf() calls.
- m = number of cache misses.
Assume normal source-level object creation without JIT allocation elimination.
Operation	Your answer
Constructor time complexity	?
Persistent cache space complexity	?
Individual cache hit time	?
Individual cache miss time	?
Total time including construction and all retrievals	?
Wrapper objects created during construction	?
Wrapper objects created during retrieval	?
Total wrapper objects created	?


Advanced follow-up
Are the total number of objects created and the number of objects currently occupying memory necessarily equal?


Answer:

| Operation | Your answer |
|---|---|
| Constructor time complexity | O(k) |
| Persistent cache space complexity | O(k) |
| Individual cache hit time | O(1) |
| Individual cache miss time | O(1) |
| Total time including construction and all retrievals | O(k+q)|
| Wrapper objects created during construction | k |
| Wrapper objects created during retrieval | m |
| Total wrapper objects created | k+m |

Are the total number of objects created and the number of objects currently occupying memory necessarily equal?
  No.
    The $k$ cached objects remain strongly referenced by the cache array for the entire lifetime of the ConfigurableIntegerCache instance, so they stay in memory.
    The $m$ uncached objects created on cache misses are not stored by the cache. As soon as the caller stops referencing them,
    they become unreachable and are reclaimed by the Garbage Collector.
  So while $k + m$ objects are created over the program's lifetime, the number actually occupying heap memory at any given moment is typically
  just $k$ plus whatever uncached objects are currently still in use (often far fewer than $k + m$).





Bug Finders :
Bug 1 — The misleading long
A developer modifies your constructor:
public ConfigurableIntegerCache(int low, int high) {

    if (high < low) {
        throw new IllegalArgumentException();
    }

    long size = high - low + 1;

    if (size > MAX_CACHE_SIZE) {
        throw new IllegalArgumentException();
    }

    this.low = low;
    this.high = high;

    this.cache = new CachedInteger[(int) size];

    for (int i = 0; i < size; i++) {
        this.cache[i] = new CachedInteger(low + i);
    }
}

The developer argues:
Since size is declared as long, integer overflow cannot happen.

Part A — Predict the behavior
Input    	                                 Mathematical size	  Actual size	Constructor behavior
low = -128, high = 127	                         256               256L             Succeeds; creates a valid 256-element cache.
low = 0, high = Integer.MAX_VALUE	             2,147,483,648	  -2,147,483,648L  Bypasses size > MAX_CACHE_SIZE, then throws NegativeArraySizeException at new CachedInteger[(int) size]
low = Integer.MIN_VALUE, high = Integer.MAX_VALUE	4,294,967,296	0L	           Bypasses size > MAX_CACHE_SIZE and silently succeeds, constructing a broken cache with cache.length == 0.


Part B — Identify the bug
1. Is the developer's argument correct?
 No. Declaring the destination variable as long does not change how the right-hand expression is evaluated.
2. At what point does overflow occur?
 During the evaluation of high - low + 1, before the result is assigned to size. Because high, low, and 1 are all ints, Java performs 32-bit int arithmetic first and only widens the already-overflowed result to long afterward.
3. Why might an invalid configuration successfully construct an object?
  For low = Integer.MIN_VALUE and high = Integer.MAX_VALUE, the 32-bit subtraction high - low wraps around to -1, and -1 + 1 wraps around to 0. Because 0L > 1_000_000 is false and new CachedInteger[0] is legal in Java,
  the constructor completes without throwing any exception.
4. Which established object invariants could be violated?
  Boundary invariant: 1 <= (long) high - (long) low + 1 <= MAX_CACHE_SIZE is broken.

  Size invariant: cache.length is 0 instead of high - low + 1 (and violates cache.length >= 1).

  Retrieval & final cache invariants: isCached(v) returns true for every int, yet valueOf(v) crashes with ArrayIndexOutOfBoundsException because cache is empty.
5. What is the smallest code modification that fixes the bug?
   long size = (long) high - low + 1;
Part C — Interview challenge
Would adding the following validation completely fix the underlying arithmetic problem?
if (size <= 0 || size > MAX_CACHE_SIZE) {
    throw new IllegalArgumentException();
}

Distinguish between preventing invalid construction and correctly calculating the mathematical result.
No—it prevents invalid construction, but it does not fix the arithmetic.
Preventing invalid construction (works by coincidence of 32-bit ranges):Given high >= low, the true mathematical value of high - low + 1 lies in $[1, 2^{32}]$:
    [1, 1_000_000] → valid, passes.
    [1_000_001, 2^{31} - 1] → positive int, caught by size > MAX_CACHE_SIZE.
    [2^{31}, 2^{32} - 1] → overflows to negative [-2^{31}, -1], caught by size <= 0.
    2^{32} → overflows to 0, caught by size <= 0.So no invalid cache can slip through.
Correctly calculating the mathematical result (still broken):size still holds a corrupted,
wrapped value rather than the true count. If you log size in an error message (e.g., "Invalid size: -2147483648"),
the output is nonsensical. More importantly, relying on wrap-around behavior to trigger a guard check is fragile—casting to long before subtracting solves the root cause cleanly.
 */