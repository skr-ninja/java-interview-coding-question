package com.interview;

import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {

       // Scanner scanner = new Scanner(System.in);
      //  int number = scanner.nextInt();

        int number =2;
        boolean isPrime = isCheckWeatherPrimeOrNot(number);
        if (isPrime) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        int n =50;
        for(int i=2; i<n ;i++){

            if(isCheckWeatherPrimeOrNot(i)){
                System.out.println("=======Prime Number===: "+i);
            }
        }
    }

    public static boolean isCheckWeatherPrimeOrNot(int number) {
        boolean isPrime = true;
        if (number <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        return isPrime;
    }

    }

