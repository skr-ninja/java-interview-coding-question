package com.interview.designpattern.creational.strategy;

public class CreditCard implements PaymentStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
