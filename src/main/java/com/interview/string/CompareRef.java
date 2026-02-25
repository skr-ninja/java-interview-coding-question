package com.interview.string;

public class CompareRef {

    public static void main(String[] args) {
        String str2 = "Sunil";
        String str = new String("Sunil");
        String str1 = new String("Sunil");

        if (str2==str1.intern()) {
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }

    }
}
