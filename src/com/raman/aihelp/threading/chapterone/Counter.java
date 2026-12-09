package com.raman.aihelp.threading.chapterone;

/*
  Exercise 3 : Identify the problem
  Suppose two threads call increment() 1,000 times each on the same Counter object.

Think about these questions:
1. What is the expected final count?
2. Is the expected count guaranteed?
3. Is count++ a single indivisible operation?
4. Can both threads read the same value before updating it?
 */
class Counter {

    private int count = 0;

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}