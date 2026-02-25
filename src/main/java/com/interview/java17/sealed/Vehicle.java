package com.interview.java17.sealed;

public sealed class Vehicle permits Car,Bike{

    public void start(){
     System.out.println("Vehicle is started");
    }
}
