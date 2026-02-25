package com.interview.DSA;

public class LinkedList {
    Node1 head;


    public void append(int data) {
        Node1 newNode = new Node1(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node1 current = head;

        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }



    public void prepend(int data) {
        Node1 newNode = new Node1(data);
        newNode.next = head;
        head = newNode;
    }


    public void removeLast() {
        if (head == null) {
            return;
        }

       if (head.next == null) {
           head = null;
           return;
       }

       Node1 current = head;
       while (current.next.next != null) {
           current = current.next;
       }

       current.next = null;
    }


    public void printList() {
       Node1 current = head;
       while (current != null) {
           System.out.print(current.data + " ");
           current = current.next;
       }
       System.out.println("null");
    }


    public static  void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.append(6);
        linkedList.append(5);
        linkedList.append(25);
        linkedList.append(30);

        linkedList.prepend(89);

        linkedList.removeLast();

        linkedList.printList();

    }
}
