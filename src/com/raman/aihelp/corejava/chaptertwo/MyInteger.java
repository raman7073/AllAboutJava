package com.raman.aihelp.corejava.chaptertwo;


public final class MyInteger {

    private final int value;

    private MyInteger(int value) {
        // TODO 1: Initialize the immutable value
        this.value = value;
    }

    private static class Cache {

        private static final int LOW = -128;
        private static final int HIGH = 127;

        private static final MyInteger[] CACHE;

        static {
            // TODO 2: Calculate the cache size
            int size = HIGH - LOW + 1;
            // TODO 3: Initialize the array
            CACHE = new MyInteger[size];
            // TODO 4: Populate all cached objects
            for (int i = 0; i < size; i++) {
                CACHE[i] = new MyInteger(LOW + i);
            }
        }
    }

    public static MyInteger valueOf(int value) {

        // TODO 5: Check the cache boundaries
        if (value >= Cache.LOW && value <= Cache.HIGH) {
            // TODO 6: Calculate the appropriate index
            int index = value - Cache.LOW;
            // TODO 7: Return cached or new object
            return Cache.CACHE[index];
        }
        return new MyInteger(value);
    }

    public int intValue() {
        // TODO 8
        return this.value;
    }

    public static void main(String[] args) {
        MyInteger t = MyInteger.valueOf(10);
        System.out.println(t);
    }
}
/*
  I implemented a bounded cache for immutable wrapper objects using a static nested class.
  During initialization,I create one wrapper object for every integer between −128 and 127.

  Since the cached values form a continuous range,
  I use direct addressing to map each numeric value to an array index by subtracting the lower boundary.

  For values within the range, the factory method returns an existing cached reference.
  For values outside the range, it constructs a new object.

  The cache invariant ensures that every index contains an object representing the lower boundary plus that index.

For a cache containing k entries, initialization takes O(k) time and space, while subsequent lookups take O(1) time.

Java's class initialization mechanism ensures that the cache is initialized safely before its contents are accessed.

 */
