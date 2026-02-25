package com.interview.oops;

import java.time.LocalDate;


//Control-Command-Shift-4  (screen-shot)
//Control-Command-3
public class Driver extends Person{

    public Driver(String name, int age, LocalDate dob,Address address) {
        super(name, age, dob, address);
    }

    @Override
    public void doSleep() {
        super.doSleep();
    }

    @Override
    public void doEat() {
        super.doEat();
    }
}
