package com.study.project.designPattern.factory;

public class NotificationFactory {


    public static Notification getNotification(String value) {

        if ("EMAIL".equals(value)) return new EmailNotification();
        if ("SMS".equals(value)) return new SMSNotification();
        throw new IllegalArgumentException("Invalid Argument");

    }
}
