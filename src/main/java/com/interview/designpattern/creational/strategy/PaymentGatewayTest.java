package com.interview.designpattern.creational.strategy;

public class PaymentGatewayTest {

    public static void main(String[] args) {

       PaymentContext paymentContext = new PaymentContext(new CreditCard());
       paymentContext.pay(1000);

    }
}
