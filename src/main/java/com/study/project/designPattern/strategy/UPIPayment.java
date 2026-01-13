package com.study.project.designPattern.strategy;

public class UPIPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Payed via UPI " + amount);
    }
}
