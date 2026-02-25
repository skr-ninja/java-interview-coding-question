package com.interview.generic;

public class Box <T>{
    T value;


    public static void main(String[] args) {

        var fields=Box.class.getDeclaredFields();
       // System.out.println(fields.getGenericType());
    }
}
