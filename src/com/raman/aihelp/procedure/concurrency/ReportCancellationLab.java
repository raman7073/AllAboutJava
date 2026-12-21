package com.raman.aihelp.procedure.concurrency;


public class ReportCancellationLab {

    static class ReportTask implements Runnable {

        @Override
        public void run() {

            for (int section = 1; section <= 10; section++) {

                // TODO 1:
                // Check whether interruption has been requested.
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Report cancelled before section " + section);
                    return;
                }

                try {

                    System.out.println(
                            "Generating section " + section
                    );

                    Thread.sleep(1000);

                } catch (InterruptedException e) {

                    // TODO 2:
                    // Preserve the interruption signal.
                    Thread.currentThread().interrupt();

                    // TODO 3:
                    // Stop report generation safely.
                    System.out.println("Report cancelled during section " + section);
                    return;
                }
            }

            System.out.println("Report completed");
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        // TODO 4: Create and start worker

        ReportTask task = new ReportTask();
        Thread worker = new Thread(task);
        worker.start();

        Thread.sleep(2500);

        // TODO 5: Request cancellation
        worker.interrupt();
        // TODO 6: Wait for worker termination
        worker.join();
        System.out.println("Main completed");
    }
}


/*

  Part A — Fundamentals
1. Does calling interrupt() guarantee that a thread terminates?
No,this is just a request.
2. What happens if a CPU-bound thread never checks its interruption status?
it will continue executing indefinitely.
3. What happens when a sleeping thread is interrupted?
it throws InterruptedException and clears the falg.
4. Why do we restore the interruption flag inside a catch block?
It might happen that the mathod catching the exception cannot propogate it or fully
handle the implentation according to cancellation policy.Therefore we restore the status
so that higher level code can detect it and respond appropriately.
5. Does isInterrupted() clear the interruption status?
No , it just checks the status.

B
1.true
2.true
3. true
4. false

C.
1. No,Acquiring an intrinsic through synchronized is not interruptible operation
2.no, once thread acquires the monitor , it can check status and act accordingly
3.yes
..
| Operation during interruption | Behaviour |
|---|---|
| `Thread.sleep()` | Throws `InterruptedException` |
| `Object.wait()` | Throws `InterruptedException` after monitor reacquisition |
| `Thread.join()` while waiting | Throws `InterruptedException` |
| Intrinsic monitor acquisition | Continues waiting |
| `ReentrantLock.lockInterruptibly()` | Can cancel acquisition by throwing `InterruptedException` |
 */
