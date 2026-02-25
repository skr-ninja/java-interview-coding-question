package com.interview.designpattern.creational.factory;

public class ReceivableFinance  implements SCFProducts {
    @Override
    public void processInvoices() {
        System.out.println("Process invoices : "+"Using receivable finance");
    }
}
