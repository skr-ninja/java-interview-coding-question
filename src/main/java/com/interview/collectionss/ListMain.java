package com.interview.collectionss;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListMain {

    public static void main(String[] args) {

       var list=new ArrayList<>(2);
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        System.out.println(list);

        var linkList= new LinkedList<>();
        linkList.add("A");
        linkList.add("B");
        linkList.add("C");
        linkList.add("D");
        linkList.add("E");

        System.out.println(linkList);
    }
}
