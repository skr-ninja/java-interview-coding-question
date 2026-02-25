package com.interview.designpattern.creational.factory;

public class VendorFinance implements SCFProducts {

    @Override
    public void processInvoices() {
        System.out.println("Process invoices : "+"Using Vendor finance");
    }
}
