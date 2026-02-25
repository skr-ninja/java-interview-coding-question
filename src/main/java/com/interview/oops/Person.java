package com.interview.oops;

import java.time.LocalDate;

public class Person implements Human {
    private String name;
    private int age;
    private LocalDate dob;
    private Address address;

    public Person(String name, int age, LocalDate dob, Address address) {
        this.name = name;
        this.age = age;
        this.dob = dob;
        this.address = address;
    }

    @Override
    public void doEat() {
    System.out.println("I am going to eat");
    }

    @Override
    public void doSleep() {
    System.out.println("I am going to sleep");
    }

    @Override
    public void doWork() {
    System.out.println("I am going to work");
    }
}
