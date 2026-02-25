package com.interview.concurrency.oddEven;

public class Printer {
    private boolean isOddTurn=true;


    public synchronized void printOddNumber(int number) throws InterruptedException {
        while (!isOddTurn) {
            wait();
        }

        System.out.println(String.format("Odd Number: %d", number));
        isOddTurn=false;
        notify(); // wake up for even number thread
    }

    public synchronized void printEvenNumber(int number) throws InterruptedException {
        while (isOddTurn) {
            wait();
        }
        System.out.println(String.format("Even Number: %d", number));
        isOddTurn=true;
        notify(); // wake for odd number thread
    }
}
