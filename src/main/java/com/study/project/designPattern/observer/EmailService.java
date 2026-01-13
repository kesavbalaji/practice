package com.study.project.designPattern.observer;

public class EmailService implements OrderObserver{
    @Override
    public void update(String orderId) {
        System.out.println("Email sent for order " + orderId);
    }
}
