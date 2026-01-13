package com.study.project.designPattern.strategy;

public class NetBanking implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Payed via Internet Banking " + amount);
    }
}
