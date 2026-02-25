package com.interview.interfaces;

public record FunTest() {

    public static void main(String[] args) {

        Calculator c = (a,b)-> a+b; // using Lamda
       int add= c.operate(1,2);
        Calculator c1 = (a,b)-> a-b; //
       int subtract= c1.operate(2,2);
       System.out.println(add);
       System.out.println(subtract);

       Calculator c2 = Integer::sum;  // using Method Ref.
      System.out.println(c2.operate(1,2));
    }
}
