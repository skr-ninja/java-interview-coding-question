package com.test3;

import java.time.LocalDate;

public class Order {
    private Long id;
    private Long customerId;
    private String productName;
    private double amount;
    private LocalDate orderDate;

    public Order(Long id, Long customerId, String productName, double amount, LocalDate orderDate) {
        this.id = id;
        this.customerId = customerId;
        this.productName = productName;
        this.amount = amount;
        this.orderDate = orderDate;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getProductName() {
        return productName;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", productName='" + productName + '\'' +
                ", amount=" + amount +
                ", orderDate=" + orderDate +
                '}';
    }
}
