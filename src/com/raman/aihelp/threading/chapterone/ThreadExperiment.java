package com.raman.aihelp.threading.chapterone;

/*
Exercise 1:Observe the main thread

 */
public class ThreadExperiment {

    public static void main(String[] args) {

        Thread current = Thread.currentThread();

        System.out.println(current.getName());

        System.out.println(current.getState());

        System.out.println(
                Runtime.getRuntime().availableProcessors()
        );
    }
}
