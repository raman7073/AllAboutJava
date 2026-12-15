package com.raman.aihelp.corejava.chaptertwo;

import java.util.*;

public class BoxingAnalyzer {

    public static void analyze(int[] values) {

        Map<Integer, Boolean> identities =
                new IdentityHashMap<>();

        Set<Integer> distinctValues =
                new HashSet<>();

        int boxingOperations = 0;

        for (int value : values) {

            // TODO 1:
            // Box the primitive value exactly once.
            Integer boxed = Integer.valueOf(value);

            // TODO 2:
            // Record the wrapper object's identity.
            identities.put(boxed, Boolean.TRUE);

            // TODO 3:
            // Record the logical numeric value.
            distinctValues.add(boxed);

            // TODO 4:
            // Increment the boxing operation count.
            boxingOperations++;
        }

        // TODO 5:
        // Print the three statistics.
        System.out.println("Boxing operations: " + boxingOperations);
        System.out.println("Distinct values: " + distinctValues.size());
        System.out.println("Unique object identities: " + identities.size());
    }

    public static void main(String[] args) {

        int[] values = {
                100, 100,
                128, 128,
                1000, 1000,
                0, 0
        };

        analyze(values);
    }
}

/*
Exercise 3 predictions:
Default cache:
Boxing operations: 8
Distinct identities: 6
Distinct values: 4
Extended cache: Assume -XX:AutoBoxCacheMax=1000.
Boxing operations: 8
Distinct identities: 4
Distinct values: 4

| Input | Boxing | Identities | Values | Result |
|---    |---:|---:|---:|---|
| `{}` | 0 | 0 | 0 | ✅ |
| `{10,10,10}` | 3 | 1 | 1 | ✅ |
| `{500,500,500}` | 3 | 3 | 1 | ✅ |
| `{-129,-128,-129,-128}` | 4 | 3 | 2 | ✅ |
| `{127,128,127,128}` | 4 | 3 | 2 | ✅ |
| `{1,2,3,4,5}` | 5 | 5 | 5 | ✅ |

Question 1 — Boxing operations
Why should you box each primitive exactly once and insert the resulting reference into both collections?

Boxing once ensures that both collections analyze the same wrapper reference,
allowing us to compare reference identity and logical equality without
introducing additional boxing operations or potentially unnecessary allocations.

Question 2 — Collection selection
Why is an ordinary HashSet<Integer> insufficient for tracking distinct wrapper object identities?
A HashSet can use reference identity as a shortcut internally,
but its uniqueness semantics are based on logical equality.

Question 3 — Boxing vs allocation
Does every boxing operation necessarily allocate a new wrapper object? Explain your reasoning.
No , if it is in cache , that one is returned directly.
Boxing does not necessarily imply allocation. Reference copying does not imply boxing.

Question 4 — Invariants
After processing the first i elements, complete the following statements:
IdentityHashMap invariant:
After processing the first i input elements, identities contains exactly one entry
for every distinct wrapper object identity encountered during those i boxing operations.

HashSet invariant:
After processing the first i input elements, distinctValues contains exactly one Integer representative for every d
istinct numeric value encountered in the processed prefix.

Counter invariant:
Because every iteration performs exactly one counted boxing operation,
 after processing i elements the counter must equal i.

Question 5 — Complexity analysis
Given:
- n = number of input elements.
- d = number of distinct numeric values.
- r = number of distinct wrapper object identities.
Determine:
Expected time complexity:
  TC O(n)
Auxiliary space complexity in terms of d and r:
O(d+r)
Worst-case auxiliary space complexity in terms of n:
O (2n) -> O(n)
 */