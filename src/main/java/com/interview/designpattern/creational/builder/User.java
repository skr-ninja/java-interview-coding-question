package com.interview.designpattern.creational.builder;

public class User {
    private String name;
    private int age;
    private String address;

    public User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.address = builder.address;

    }

    public static class Builder {
        private String name;
        private int age;
        private String address;
        public Builder name(String name) {
            this.name = name;
           return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }
        public Builder address(String address) {
            this.address = address;
            return this;
        }
        public User build() {
            return new User(this);
        }
    }


    public static void main(String[] args) {

        User user = new User.Builder().name("user").address("DELHI").age(45).build();
    }
}
