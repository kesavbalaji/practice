package com.study.project.designPattern.factory;

public class FactoryMainClass {

    public static void main(String[] args) {

        //Create objects based on input without exposing new.

        Notification notification = NotificationFactory.getNotification("EMAIL");
        notification.send();
    }
}
