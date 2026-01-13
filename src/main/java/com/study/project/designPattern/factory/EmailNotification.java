package com.study.project.designPattern.factory;

public class EmailNotification implements Notification {

    @Override
    public void send() {
        System.out.println("Email Sent...");
    }
}
