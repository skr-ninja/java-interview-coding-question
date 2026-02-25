package com.interview.designpattern.creational.strategy;

@FunctionalInterface
public interface PaymentStrategy {
    void pay(double amount);

    default void add() {
        System.out.println("Pay with Paypal");
    }
}
