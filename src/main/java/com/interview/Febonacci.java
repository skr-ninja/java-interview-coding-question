package com.interview;

public class Febonacci {



    public static  void main(String[] args) {

        int n =5;
        System.out.println(fib2(n));
    }


    public static int fib(int n) {
        int firstTerm = 0;
        int secondTerm = 1;

        for (int i = 2; i <=n; i++){
            int nextTerm = firstTerm + secondTerm;
            firstTerm = secondTerm;
            secondTerm = nextTerm;
        }
        return secondTerm;
    }

    public static String fib2 (int n){
        StringBuilder sb = new StringBuilder();
       int firstTerm = 0;
       int secondTerm = 1;

        sb.append(firstTerm);

        if (n == 1) {
            return sb.toString();
        }

        sb.append( " "+secondTerm);
       for (int i = 2; i <=n; i++){
           int nextTerm = firstTerm + secondTerm;
           firstTerm = secondTerm;
           secondTerm = nextTerm;

           sb.append( " "+nextTerm);

       }

        return sb.toString();
    }
}
