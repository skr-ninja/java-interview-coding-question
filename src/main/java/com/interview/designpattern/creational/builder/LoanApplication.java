package com.interview.designpattern.creational.builder;

public class LoanApplication {
    private String applicantName;
    private double amount;
    private String productType;


    LoanApplication(Builder builder) {
        this.applicantName = builder.applicantName;
        this.amount = builder.amount;
        this.productType = builder.productType;
    }

    public static class Builder {
        private String applicantName;
        private double amount;
        private String productType;

        public Builder applicantName(String applicantName) {
            this.applicantName = applicantName;
            return this;
        }

        public Builder amount(double amount) {
            this.amount = amount;
            return this;
        }

        public Builder productType(String productType) {
            this.productType = productType;
            return this;
        }

        public LoanApplication build() {
            return new LoanApplication(this);
        }
    }
}
