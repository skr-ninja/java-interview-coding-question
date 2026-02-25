package com.interview.oops;

import java.time.LocalDate;

public class Manager extends Person {

    public Manager(String name, int age, LocalDate dob, Address address) {
        super(name, age, dob, address);
    }

    @Override
    public void doWork() {
        System.out.println("Manager is going to work");
    }

    @Override
    public void doEat() {
        System.out.println("Manager is going to eat");
    }

    @Override
    public void doSleep() {
        System.out.println("Manager is going to sleep");
    }
}
