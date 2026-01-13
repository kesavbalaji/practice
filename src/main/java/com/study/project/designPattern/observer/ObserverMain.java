package com.study.project.designPattern.observer;

public class ObserverMain {


    //Observer defines a one-to-many relationship where changes in one object notify all dependents.

    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        orderService.addObserver(new EmailService());
        orderService.addObserver(new InventoryService());

        orderService.placeOrder("ODR001");
    }
}
