package com.interview.designpattern.creational.singleton;

public class SingleTon {

    public static SingleTon instance = new SingleTon();

    private SingleTon() {}

    public static SingleTon getInstance() {
         if(instance == null) {
             synchronized (SingleTon.class) {
                 if(instance == null) {
                     instance =new SingleTon();
                 }
             }
         }

        return instance;
    }

    public void show(){
        System.out.println("I am SingleTon");
    }

    public static void main(String[] args) {
        SingleTon singleTonInstance = SingleTon.getInstance();
        SingleTon singleTonIntance2 = SingleTon.getInstance();

        if(singleTonInstance == singleTonIntance2){
            System.out.println("SingleTon is the same instance");
        }


         String a = "Test";
         String b  = new String("Test");

         System.out.println(a==b);
         System.out.println(a.equals(b));
    }
}
