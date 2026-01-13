package com.study.project.designPattern.factory;

public class SMSNotification implements Notification {
    @Override
    public void send() {
        System.out.println("SMS Sent...");
    }
}
