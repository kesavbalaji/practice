package com.study.project.designPattern.strategy;

public class CardPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Payed via card " + amount);
    }
}
