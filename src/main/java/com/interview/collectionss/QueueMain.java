package com.interview.collectionss;

import org.springframework.cglib.core.Block;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;

public class QueueMain {

    public static void main(String[] args) throws InterruptedException {

        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println(queue);

        System.out.println(queue.peek()); //
        System.out.println(queue.poll()); // remove the first element

        System.out.println(queue.offer(50));// add element in last
        System.out.println("=="+queue.element());
        System.out.println(queue);

        Deque<Integer> deque = new LinkedList<>(); //
        deque.add(101);
        deque.add(102);
        deque.add(103);

        System.out.println("====Remove from first element ===="+deque.removeFirst());
        System.out.println("====Remove from last element ===="+deque.removeLast());
        System.out.println("========"+deque);

        //==============================================
        // Priority queue
        //==============================================

        Queue<Integer> queue2 = new PriorityQueue<>();
        queue2.add(101);
        queue2.add(102);
        queue2.add(106);
        queue2.add(107);
        queue2.add(100);
        queue2.add(103);

        System.out.println("======Priority============="+queue2);

        //======================================
        // =======ArrayDeque====================
         //=======================================

        Deque<Integer> queue3 = new ArrayDeque<>();
        queue3.offerFirst(1100);
        queue3.offerLast(1101);

        System.out.println(queue3.pollFirst()); // 1
        System.out.println(queue3);

        //=======================================
        // BlockingQue
        //==========================================

        BlockingQueue<Integer> blockingQueue = new ArrayBlockingQueue<>(2);
        blockingQueue.put(101);
        blockingQueue.put(102);
        //blockingQueue.add(103);
        System.out.println("========blockingQueue======="+blockingQueue);

        System.out.println(blockingQueue.take());
        System.out.println(blockingQueue.take());
        blockingQueue.put(103);
        System.out.println(blockingQueue);


    }
}
