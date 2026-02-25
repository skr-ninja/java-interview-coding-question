package com.interview.java8;

@FunctionalInterface
public interface Consumer<T> {
    void accept(T t);
}
