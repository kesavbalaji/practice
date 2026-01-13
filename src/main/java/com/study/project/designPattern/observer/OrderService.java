package com.study.project.designPattern.observer;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    List<OrderObserver> orderObservers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        orderObservers.add(observer);
    }

    public void placeOrder(String orderId) {
        System.out.println("Order placed: " + orderId);
        notifyObserver(orderId);
    }

    private void notifyObserver(String orderId) {
        for (OrderObserver orderObserver : orderObservers) {
            orderObserver.update(orderId);
        }
    }
}
