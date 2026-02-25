package com.interview.designpattern.creational.factory;

public class FinanceFactory {

    public static SCFProducts getSCFProducts(String productType) {

        return switch (productType) {

            case "VENDOR" -> new VendorFinance();
            case "RECEIVABLE" -> new ReceivableFinance();
            default -> throw new IllegalArgumentException("Unknown product type : " + productType);
        };
    }
}
