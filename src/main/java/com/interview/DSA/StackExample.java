package com.interview.DSA;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackExample {

    public static void main(String[] args) {

        Deque<String> stack = new ArrayDeque<>();

        // push the element on the top
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");

        System.out.println("Stack :"+stack);

        // peek top element (Without Removing)
        System.out.println("Top of element : "+stack.peek());

        // pop element (remove from top)

        System.out.println("Pop element : "+stack.pop());
        System.out.println("Pop element : "+stack.pop());

        System.out.println(stack);
    }
}
