package com.test2;

public class EvenOdd {

    private boolean isOddTurn=true;

    public synchronized void odd(int n) {
        try {
           while (!isOddTurn) {
               wait();
           }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        isOddTurn=false;
        System.out.println("=====odd======" + n);
        notify();

    }

    public synchronized void even(int n) {
        try {
            while (isOddTurn) {
                wait();
            }


        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        isOddTurn=true;
        System.out.println("=====even======" + n);
        notify();
    }
}
