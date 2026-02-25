package com.interview.DSA;


import java.util.HashMap;

public class SimpleLinkedList {

    Node head;


    static class Node {
        int data;
        Node next;

        Node(int data) {
        this.data = data;
        this.next = null;
        }
    }

    public static void main(String [] args) {
        SimpleLinkedList list = new SimpleLinkedList();

        // Assign the values
        list.head = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);

        // connect the nodes
        list.head.next = second;
        second.next = third;

        // printing the nodes

        while (list.head.next != null) {
            System.out.print(list.head.data + " ");
            list.head = list.head.next;
        }
    }

    HashMap<String,String> stringStringHashMap = new HashMap<>();
}
