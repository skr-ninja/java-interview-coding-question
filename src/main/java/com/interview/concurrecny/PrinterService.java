package com.interview.concurrecny;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class PrinterService {

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();

    boolean isRunning = true;
    private final BlockingQueue<String> queue = new ArrayBlockingQueue<>(1);
    private boolean isOddTurn = false;

    public synchronized void odd(int n) throws InterruptedException {
        while (!isRunning) {
            wait();

        }
        System.out.println("====ODD=======: " + n);
        isRunning = false;
        notify();
    }

    public synchronized void even(int n) throws InterruptedException {
        while (isRunning) {
            wait();

        }
        System.out.println("====EVEN=======: " + n);
        isRunning = true;
        notify();
    }


    public void odd1(int n) throws InterruptedException {
        lock.lock();
        try {
            while (!isRunning) {
                condition.await();
            }

            System.out.println("====ODD1=======: " + n);
            isRunning = false;
            condition.signal();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public void even1(int n) throws InterruptedException {
        lock.lock();
        try {
            while (isRunning) {
                condition.await();
            }
            System.out.println("====ODD1=======: " + n);
            isRunning = false;
            condition.signal();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }
}
