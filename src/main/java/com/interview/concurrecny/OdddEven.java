package com.interview.concurrecny;

public class OdddEven {

    public static void main(String[] args) {

        PrinterService printerService = new PrinterService();

        Runnable r = () -> {
            for (int i = 1; i <10; i+=2) {
                try {
                    printerService.odd(i);


                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Runnable r1 = () -> {
           for (int i = 2; i <=10; i+=2) {

                    try {
                        printerService.even(i);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
           }
        };


        Thread thread = new Thread(r);
        thread.start();
        Thread thread1 = new Thread(r1);
        thread1.start();
    }
}
