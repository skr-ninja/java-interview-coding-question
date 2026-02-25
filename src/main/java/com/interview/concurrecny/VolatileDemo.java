package com.interview.concurrecny;

public class VolatileDemo {
     boolean running = true;

    public void start() {
        new Thread(() -> {
            while (running) {
                System.out.println("Stopped");
                running = false;
            }
        }).start();
    }


    public static void main(String[] args) throws InterruptedException {

        var volatileDemo = new VolatileDemo();
        volatileDemo.start();
    }

}



