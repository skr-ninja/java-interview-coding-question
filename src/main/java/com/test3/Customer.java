package com.test3;

import java.util.List;

public class Customer {
    long customerId;
    List<Order> orders;

    public Customer(long customerId, List<Order> orders) {
        this.customerId = customerId;
         this.orders = orders;
    }
}
