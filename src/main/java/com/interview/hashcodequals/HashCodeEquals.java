package com.interview.hashcodequals;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class HashCodeEquals {

    public static void main(String[] args) {
        Person person =new Person("Sunil",38);
        Person person2 =new Person("Sunil",38);

        Set<Person> set =new HashSet<Person>();
        set.add(person);
        set.add(person2);
        System.out.println("===="+set.size());

        for(Person p:set){
            System.out.println("========"+p.hashCode());
        }
    }
}

class Person {
    String name;
    int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Person person = (Person) object;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}

