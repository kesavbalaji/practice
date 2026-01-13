package com.study.project.designPattern.strategy;

public class StrategyMainClass {


    //Different business rules (payment, discount, Kafka processing logic).

    //Strategy encapsulates algorithms and allows behavior change at runtime without if-else chains.

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.setStrategy(new NetBanking());
        paymentService.pay(1000);

        paymentService.setStrategy(new UPIPayment());
        paymentService.pay(286);
    }
}
