package com.raman.aihelp.threading.chaptertwo;

/*
*  Exercise 2 — Predict execution threads
*
* */
public class ExecutionOrder {

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            System.out.println(
                    Thread.currentThread().getName()
            );

        }, "Worker-1");

        Thread t2 = new Thread(() -> {

            System.out.println(
                    Thread.currentThread().getName()
            );

        }, "Worker-2");

        // TODO 1: Predict the executing thread
        t1.run();

        // TODO 2: Predict the executing thread
        t2.start();

        // TODO 3: Predict the executing thread
        t1.start();

        // TODO 4: Determine possible output orders
    }
}
