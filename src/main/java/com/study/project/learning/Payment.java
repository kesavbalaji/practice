package com.study.project.learning;


@FunctionalInterface
public interface Payment {

    void paymentInfo();

    default void log() {
        System.out.println("Logging");
    }

    static void info() {
        System.out.println("Static");
    }
}
