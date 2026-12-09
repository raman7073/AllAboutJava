package com.raman.aihelp.threading.chaptertwo;

/*
 * Exercise 5 — Observe all six thread states
 *Create a program that demonstrates NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING and TERMINATED.
 *
 * */


public class ThreadStateLab {

    private static final Object lock = new Object();

    public static void main(String[] args)
            throws InterruptedException {

        // TODO 1: NEW
        Thread unstarted = new Thread(
                () -> {
                }, "New-Worker"
        );

        // TODO 2: RUNNABLE
        Thread cpu = new Thread(() -> {

            while (!Thread.currentThread().isInterrupted()) {
                // Simulate CPU-bound work

            }

        }, "CPU-Worker");


        // TODO 3: TIMED_WAITING
        Thread sleeper = new Thread(() -> {

            try {
                Thread.sleep(60_000);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Sleeping-Worker");


        // TODO 4: WAITING
        Thread waiter = new Thread(() -> {

            try {
                cpu.join();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Joining-Worker");


        // TODO 5: BLOCKED
        Thread blocked = new Thread(() -> {

            synchronized (lock) {
                // Executes after main releases lock
            }

        }, "Blocked-Worker");


        try {

            cpu.start();
            sleeper.start();
            waiter.start();

            synchronized (lock) {

                blocked.start();

                // TODO 6: Observe thread states

                observe(unstarted, Thread.State.NEW);

                observe(cpu, Thread.State.RUNNABLE);

                observe(blocked, Thread.State.BLOCKED);

                observe(waiter, Thread.State.WAITING);

                observe(sleeper, Thread.State.TIMED_WAITING);

            } // Main releases monitor here

        } finally {

            // TODO 7: Request cancellation

            cpu.interrupt();
            sleeper.interrupt();

            // TODO 8: Wait for termination

            cpu.join();
            sleeper.join();
            waiter.join();
            blocked.join();
        }

        unstarted.start();
        unstarted.join();

        observe(unstarted, Thread.State.TERMINATED);
        observe(cpu, Thread.State.TERMINATED);
    }


    private static void observe(
            Thread thread,
            Thread.State expected)
            throws InterruptedException {

        long start = System.nanoTime();

        Thread.State actual;

        while ((actual = thread.getState()) != expected) {

            if (System.nanoTime() - start >= 5_000_000_000L) {

                throw new IllegalStateException(
                        thread.getName()
                                + ": expected " + expected
                                + ", observed " + actual
                );
            }

            Thread.sleep(1);
        }

        System.out.println(
                thread.getName() + " -> " + actual
        );
    }
}
