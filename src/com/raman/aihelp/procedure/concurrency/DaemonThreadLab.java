package com.raman.aihelp.procedure.concurrency;


public class DaemonThreadLab {

    public static void main(String[] args)
            throws InterruptedException {

        Thread worker = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {

                System.out.println("Worker step: " + i);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.println("Worker completed");
        });

        // TODO 1:
        // Configure worker as a daemon thread.
        worker.setDaemon(true);
        // TODO 2:
        // Print its daemon status.
        System.out.println(worker.isDaemon());
        // TODO 3:
        // Start the worker.
        worker.start();

        Thread.sleep(2200);

        System.out.println("Main completed");

        // TODO 4:
        // Modify the program so that main waits
        // for the daemon worker to finish.
       worker.join();
    }
}


/*
8. Predict the behaviour before executing each scenario.
   Scenario   	Configuration
   A	      Non-daemon worker without join
  -->All steps completed, Main Completed
   B        	Daemon worker without join
  -->All steps not completed
  C	            Daemon worker with join
  -->All steps completed, Main Completed


 9.
1. Does terminating the main thread always terminate the JVM?
no
2. Can a sleeping non-daemon thread keep the JVM alive?
yes
3. Can a daemon thread create a non-daemon thread?
yes,A daemon thread can create a non-daemon platform thread.

By default, a platform thread created using the standard constructor inherits the daemon status of its creating thread.
 However, that status can be explicitly changed before starting it.
4. Can main call join() on a daemon thread?
yes
5. Is a daemon thread guaranteed to execute its finally block when the JVM terminates?
no
6. Can a daemon thread and a non-daemon thread compete for the same monitor?
yes
7. What happens if a non-daemon thread remains indefinitely in the WAITING state?
keeps JVM alive


Interview Scenerio:
Since the audit records were being persisted asynchronously by daemon threads,
JVM termination during deployment could have stopped those threads before they
finished processing the pending records.

I would use managed background workers with graceful shutdown so that pending
tasks have an opportunity to complete. For business-critical audit records,
I would also introduce durable storage or a persistent message queue with
retry and idempotent processing, allowing unfinished work to be recovered after an application restart.

 */