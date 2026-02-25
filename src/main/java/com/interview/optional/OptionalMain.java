package com.interview.optional;

import java.util.Optional;

public class OptionalMain {


    public static void main(String[] args) {

        Optional<String> optional = Optional.of("Sunil");

        System.out.println(optional.get());

       // Optional<String> optional2 = Optional.empty();
      //  System.out.println(optional2.get());


        User user = new User(1, "Sunil", 9);
         Optional.of(user)
                .map(User::age)
                .ifPresent(System.out::println);
    }
}
