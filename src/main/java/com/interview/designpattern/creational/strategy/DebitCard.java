package com.interview.designpattern.creational.strategy;

public class DebitCard implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Debit Card");
    }
}
