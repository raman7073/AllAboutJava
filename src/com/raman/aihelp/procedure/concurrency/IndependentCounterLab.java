package com.raman.aihelp.procedure.concurrency;

public class IndependentCounterLab {
    static int value = 0;

    void increment() {
        int step = 1;
        value = value + step;
    }
    public static void main(String[] args)
            throws InterruptedException {

        // TODO 1:
        // Create two independent Counter objects.

         IndependentCounterLab i1 = new IndependentCounterLab();
         IndependentCounterLab i2 = new IndependentCounterLab();
        // TODO 2:
        // Create two threads.
        // Each thread should access a different Counter.
        Thread t1 = new Thread(()->{
              i1.increment();
        });
        Thread t2 = new Thread(()->{
             i2.increment();
        });

        // TODO 3:
        // Start both threads and wait for completion.
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // TODO 4:
        // Print both Counter values.
        System.out.println(i1.value);
        System.out.println(i2.value);

    }
}
/*
Although each thread has its own execution stack, threads within the same JVM can access shared heap objects.
When multiple threads access the same mutable state without appropriate coordination,
and correctness depends on their execution order, a race condition can occur.
 */