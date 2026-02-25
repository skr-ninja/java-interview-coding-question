package com.interview;

public class Factorial {
    public static void main(String[] args) {

       System.out.println(calculatefactnth(5));
    }

    public static int calculatefactnth(int n) {

        if (n <= 0) {
            return n * (n - 1);
        }
        return n;
    }


}
