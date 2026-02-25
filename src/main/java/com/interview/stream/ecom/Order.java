package com.interview.stream.ecom;

import java.util.List;

class Order {
    int orderId;
    List<Product> products;

    Order(int orderId, List<Product> products) {
        this.orderId = orderId;
        this.products = products;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", products=" + products +
                '}';
    }
}

