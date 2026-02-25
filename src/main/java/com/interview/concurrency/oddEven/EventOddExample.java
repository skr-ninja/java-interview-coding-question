package com.interview.concurrency.oddEven;

public class EventOddExample {
    public static void main(String[] args) throws InterruptedException {

        Printer printer = new Printer();


        Runnable odd = ()->{

            for (int i = 1; i <= 10; i++) {
                try {
                    printer.printOddNumber(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };


        Runnable even = ()->{
            for (int i = 2; i <=10; i++) {
                try {
                    printer.printEvenNumber(i);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };


        new Thread(odd).start();
        new Thread(even).start();
    }

}
