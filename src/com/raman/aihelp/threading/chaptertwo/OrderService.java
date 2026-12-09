package com.raman.aihelp.threading.chaptertwo;

/*
 * Exercise 3 — Concurrent order validation
 *Inventory validation takes two seconds. Address validation takes three seconds.
 *
 * */

public class OrderService {

    public static void main(String[] args)
            throws InterruptedException {

        Thread inventory = new Thread(() -> {

            // TODO 1: Simulate 2 seconds of work
            // Handle interruption correctly
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

        });

        Thread address = new Thread(() -> {

            // TODO 2: Simulate 3 seconds of work
            // Handle interruption correctly
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

        });

        long start = System.nanoTime();

        // TODO 3: Start both tasks concurrently
        inventory.start();
        address.start();

        // TODO 4: Wait for both tasks to complete
        inventory.join();
        address.join();
        long end = System.nanoTime();

        System.out.println("Validation completed");

        // TODO 5: Print elapsed time in milliseconds
        System.out.println(end - start);
    }
}
