package com.interview.designpattern.creational.builder;

public class BuilderApplicationTest {

    public static void main(String[] args) {

        new LoanApplication.Builder().applicantName("Sunil").amount(10).build();
    }
}
