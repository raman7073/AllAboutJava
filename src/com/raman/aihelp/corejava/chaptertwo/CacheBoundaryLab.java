package com.raman.aihelp.corejava.chaptertwo;

public class CacheBoundaryLab {

    public static boolean sharesIdentity(int value) {

        // TODO 1:
        // Obtain two Integer references independently
        // using Integer.valueOf().
        Integer a = Integer.valueOf(value);
        Integer b = Integer.valueOf(value);

        // TODO 2:
        // Compare their reference identity.
        return a == b;
    }

    public static void main(String[] args) {

        int[] values = {
                -129, -128, -1, 0,
                1, 127, 128, 500, 1000
        };

        // TODO 3:
        // Iterate over values and print whether
        // each pair shares the same identity.
        for (int num : values) {
            System.out.println(num + " : " + sharesIdentity(num));
        }
    }
}

/*
java -XX:AutoBoxCacheMax=1000 CacheBoundaryLab

| Value | Default OpenJDK cache | Extended cache (high = 1000) |
|---:    |  :---:    |:---:    |
| -129   | false     | false   |
| -128   | true      | true    |
| -1     | true      | true    |
| 0      | true      | true    |
| 1      | true      | true    |
| 127    | true      | true    |
| 128    | false     | true    |
| 500    | false     | true    |
| 1000   | false     | true    |


1. Which identity results are guaranteed by the Integer.valueOf() API?
   for integer between -128 to 127
2. Why does extending the upper boundary not affect -129?
   it only set max boundary
3. Can you guarantee that Integer.valueOf(1000) == Integer.valueOf(1000) is false across every Java implementation?
   no
4. How many entries will the cache contain after extending its upper boundary to 1000?
   1129
5. Does extending the cache change the behavior of Integer.equals()?
   no,Caching affects object reuse and potentially reference identity, not the logical equality contract.
 */
