package com.raman.aihelp.procedure.concurrency;


public class RaceConditionLab {

    static class Counter {

        int value = 0;

        void increment() {
            value++;
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        Counter counter = new Counter();

        // TODO 1:
        // Create thread T1.
        // Increment the shared counter 100,000 times.
         Thread T1 = new Thread(()->{
             for (int i = 0; i < 100000; i++) {
                 counter.increment();
             }
         });
        // TODO 2:
        // Create thread T2.
        // Increment the same counter 100,000 times.
        Thread T2 = new Thread(()->{
            for (int i = 0; i < 100000; i++) {
                counter.increment();
            }
        });
        // TODO 3:
        // Start both threads.
        T1.start();
        T2.start();

        // TODO 4:
        // Wait for both threads to terminate.
        T1.join();
        T2.join();

        System.out.println(
                "Actual value: " + counter.value
        );

        System.out.println(
                "Expected value: 200000"
        );
    }
}

/*
A
1. Is shared mutable data sufficient by itself to prove that a race condition exists?
race condition is possible but gurantees nothing
2. Why is value++ not an atomic operation?
internally , it has 3 operations.
3. Can a single-core processor experience race conditions?
yes, due to context switching
4. Can two threads sharing an object be thread-safe if they only read its immutable state?
yes
5. Can calling join() after both threads start prevent lost updates?
no,join() provides a completion guarantee, not mutual exclusion between concurrently executing worker threads.


B.
1. What is the expected result after both threads complete?
20
2. What result is possible if both threads read 10 before either writes?
15
3. Construct the execution sequence that produces this result.
both reads 10 and add 5 which results to 15


C

1. What problem can occur?
race condition due to check then act, both cn read balance 1000 and withdraw 800
2. Is protecting only the balance update sufficient?
no ,whole critical section needs to be protected
3. Which entire region of code must be coordinated to maintain the business rule?
   if then act
 */