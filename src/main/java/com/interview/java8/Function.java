package com.interview.java8;

@FunctionalInterface
public interface Function <T,R>{
    R apply(T t);
}
