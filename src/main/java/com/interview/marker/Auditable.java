package com.interview.marker;


interface Auditable {

}


class Transaction implements Auditable {
   private long id;
   private double amount;
}

class AuditProcessor {

    public static void process(Object object) {

        if (object instanceof Auditable) {
           System.out.println("Auditable enabled: " + object.getClass().getName());
        }
        else{
         System.out.println("Auditable disabled: " + object.getClass().getName());
        }
    }


    public class MarkerDemo{

        public static void main(String[] args) {

            Transaction transaction = new Transaction();
            AuditProcessor.process(transaction);
        }
    }
}