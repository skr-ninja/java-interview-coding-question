package com.interview.oops;

import java.time.LocalDate;

public class TestMethod {

    public static void main(String[] args) {

        Address address = new Address("123 Main St", "London", "CA", "94043");

        Manager manager = new Manager("Sunil", 25, LocalDate.of(1999, 12, 12), address);
        manager.doSleep();


        Person p1 = new Person("Sunil1`", 25, LocalDate.of(1999, 12, 12), address);


    }
}
