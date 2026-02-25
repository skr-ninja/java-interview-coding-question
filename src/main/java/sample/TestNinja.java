package sample;


import java.util.*;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.stream.Collectors;

import static java.util.List.of;

public class TestNinja {

    public static void main(String[] args)  throws InterruptedException {

       // name,mailId ,gender

        Person p = new Person.Builder()
                 .setName("Sunil")
                 .setGender("Female")
                 .setEmailId("Rathoursunil1@gmail.com").build();

        Person p1 = new Person.Builder()
                .setName("Sunil")
                .setGender("Female")
                .setEmailId("abc@gmail.com").build();

        Person p2 = new Person.Builder()
                .setName("Sunil")
                .setGender("Male")
                .setEmailId("xyz@gmail.com").build();



        List<Person> peopleList = List.of(p,p1,p2);

        List<String> emailId= peopleList
                             .stream()
                             .filter(pe->pe.gender.equals("Male"))
                             .map(pe->pe.emailId)
                             .toList();



        System.out.println(emailId);


        Map<String, List<String>> list = peopleList
                .stream()
                .collect(Collectors.groupingBy(Person::getGender,
                        Collectors.mapping(Person::getEmailId, Collectors.toList()))
                );

        System.out.println(list);

        Map<String, List<Person>> list2 = peopleList
                .stream().collect(Collectors.groupingBy(Person::getGender, Collectors.toList()));

      /*  List<String> personalList = list.stream()
                .filter(p -> p.getGender().equals("M"))
                .map(Person::getMailId)   // or p -> p.getMailId()
                .collect(Collectors.toList());

        List<String> personLis


        for(var i=0; i<=3; i++){
            setTimeout(() =>{
                    console.log(i);
    },100);
        }*/


        List<Integer> number= List.of(1,2,3,4,5);

        int sum= number.stream().reduce(0, (a,b)->a+b);

        System.out.println("-----sum-----"+sum);

        int product= number.stream().reduce(1,(a,b)->a*b);

        System.out.println("==product---"+product);

        List<String> list1 = List.of("Java", "is","awesome");

        String s = list1.stream().reduce("", (a, b) -> a + " " + b);
        System.out.println(s);


        List<Integer> numList= List.of(10,100,40,30, 102);

        int max = numList.stream().reduce(0, (a, b) -> a > b ? a : b);
        System.out.println(max);

        String longestStr = list1.stream().reduce("", (a, b) -> a.length() > b.length() ? a : b);

        System.out.println(longestStr);



        List<String> names = Arrays.asList("rohit", "urmila", "rohit", "urmila", "ram", "sham", "sita", "gita");

        names.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);


        List<Integer> oneToTen = of(1, 2, 3,2, 4, 5, 6, 7, 8, 9, 10);
        oneToTen.stream().distinct().forEach(System.out::println);

       Set<Integer> duplicateElement =new HashSet<>();
        Set<Integer> duplicateElements=oneToTen.stream().filter(d-> ! duplicateElement.add(d)).collect(Collectors.toSet());

        System.out.println("=============="+duplicateElements);


        String test = "sunil kumar rathour";

        String reversed = test.chars()
                .mapToObj(c -> String.valueOf((char)c)).reduce("", (a,b)->b+a);
        System.out.println(reversed);



        String str1 = "I love Java";

        String sentence = Arrays.stream(str1.split(" ")).
                map(sr -> new StringBuilder(sr).reverse().toString()).collect(Collectors.joining(" "));

        System.out.println(sentence);



        // PriorityBlockingQueue<Integer> oddQueue = new PriorityBlockingQueue<>(1);
        // PriorityBlockingQueue<Integer> evenQueue = new PriorityBlockingQueue<>(1);

        final boolean[] isOddEven = {false};
         Runnable runnable1 = () -> {
             for (int i = 1; i < 10; i=i+2) {
                 synchronized (TestNinja.class) {

                     while (!isOddEven[0]) {
                         System.out.println("====Odd======"+i);
                     }
                     isOddEven[0] =true;
                     try {
                         TestNinja.class.notify();
                         TestNinja.class.wait();
                     } catch (InterruptedException e) {
                         throw new RuntimeException(e);
                     }


                 }

             }
         };

         runnable1.run();


         Runnable runnable2 = () -> {
           for (int i = 2; i < 10; i=i+2) {
               synchronized (TestNinja.class) {
                   System.out.println("====Even======"+i);
                   while (!isOddEven[0]) {
                       System.out.println("====Odd======"+i);
                   }
                   TestNinja.class.notify();
               }
           }
         };
         runnable2.run();


    }
}
