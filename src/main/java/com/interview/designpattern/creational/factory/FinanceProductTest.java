package com.interview.designpattern.creational.factory;

public class FinanceProductTest {

    public static void main(String[] args) {

       FinanceFactory.getSCFProducts("VENDOR").processInvoices();
    }
}
