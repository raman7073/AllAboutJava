package com.raman.aihelp.threading.chaptertwo;

/*
 * Exercise 1 — Create an OrderTask
 * Implement a task that accepts an order ID and prints the ID along with the executing thread's name.
 * */
class OrderTask implements Runnable {

    private final int orderId;

    public OrderTask(int orderId) {
        // TODO 1: Initialize orderId
        this.orderId = orderId;
    }

    @Override
    public void run() {
        // TODO 2: Obtain current thread name
        Thread current = Thread.currentThread();

        // TODO 3: Print order ID and thread name
        System.out.println(
                "Order ID: " + orderId
                        + " | Thread: " + current.getName()
        );
    }

}

public class Main {

    public static void main(String[] args) {

        // TODO 4: Create three OrderTask objects
        OrderTask task1 = new OrderTask(100);
        OrderTask task2 = new OrderTask(101);
        OrderTask task3 = new OrderTask(102);
        // TODO 5: Create three named threads
        Thread t1 = new Thread(task1, "t1");
        Thread t2 = new Thread(task2, "t2");
        Thread t3 = new Thread(task3, "t3");
        // TODO 6: Start all three threads
        t1.start();
        t2.start();
        t3.start();

    }
}
