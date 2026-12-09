package com.raman.aihelp.threading.chaptertwo;

/*
 *    Exercise 4 — Graceful cancellation
 *Implement an order-processing worker that processes one simulated order every 500 milliseconds.
 *
 *
 * */
class OrderWorker implements Runnable {

    @Override
    public void run() {

        try {

            // TODO 1: Continue until interrupted
            while (!Thread.currentThread().isInterrupted()) {
                // TODO 2: Simulate order processing
                System.out.println("Processing Order");
                // TODO 3: Pause for 500 milliseconds
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {

            // TODO 4: Handle cancellation correctly
            // Restore interruption status
            Thread.currentThread().interrupt();

            System.out.println("Cancellation received");

        } finally {

            // TODO 5: Print cleanup message
            System.out.println("Cleanup ......");
        }
    }
}

public class OrderThread {

    public static void main(String[] args)
            throws InterruptedException {

        Thread worker = new Thread(
                new OrderWorker()
        );

        // TODO 6: Start worker
        worker.start();

        // TODO 7: Wait for 3 seconds
        Thread.sleep(3000);
        // TODO 8: Request cancellation
        worker.interrupt();
        // TODO 9: Wait for worker termination
        worker.join();
        System.out.println("Application stopped");
    }
}

