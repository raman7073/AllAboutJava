package com.raman.aihelp.procedure.concurrency;


public class ConcurrencyLab {

    static void fetchData(String name, long delay) {
        try {
            System.out.println(name + " started");

            Thread.sleep(delay);

            System.out.println(name + " completed");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        long start = System.currentTimeMillis();

        Thread t1 = new Thread(
                () -> fetchData("Project API", 2000)
        );

        Thread t2 = new Thread(
                () -> fetchData("Transaction API", 3000)
        );

        // TODO 1:
        // Start both threads so their tasks can overlap.
         t1.start();
         t2.start();

        // TODO 2:
        // Wait for both threads to complete.
        t1.join();
        t2.join();

        long end = System.currentTimeMillis();

        System.out.println(
                "Total time: " + (end - start) + " ms"
        );
    }
}
/*
- What would the total time be with sequential execution?
 5000 ms
- What would the approximate total time be with concurrent execution?
3000 ms
- Would the two completion messages always appear in the same order?
   Different outputs are possible because the scheduler determines when the threads execute.
 */