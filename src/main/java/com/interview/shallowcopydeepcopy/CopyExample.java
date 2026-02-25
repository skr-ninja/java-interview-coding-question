package com.interview.shallowcopydeepcopy;

class Address {
    String city;
    String country;

    public Address(String city, String country) {
        this.city = city;
        this.country = country;
    }
}

class Person implements Cloneable {
    String name;
    Address address;

    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Shallow copy (default clone)
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); // shallow copy
    }

    // Deep copy (manual cloning)
    protected Person deepClone() {
        Address newAddress = new Address(address.city, address.country);
        return new Person(this.name, newAddress);
    }
}

public class CopyExample {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address address = new Address("Delhi", "India");
        Person original = new Person("Sunil", address);

        // Shallow copy
        Person shallowCopy = (Person) original.clone();

        // Deep copy
        Person deepCopy = original.deepClone();

        System.out.println("Before modification:");
        System.out.println("Original: " + original.address.city);
        System.out.println("Shallow Copy: " + shallowCopy.address.city);
        System.out.println("Deep Copy: " + deepCopy.address.city);

        // Modify nested object
        original.address.city = "Mumbai";

        System.out.println("\nAfter modification:");
        System.out.println("Original: " + original.address.city);
        System.out.println("Shallow Copy: " + shallowCopy.address.city);
        System.out.println("Deep Copy: " + deepCopy.address.city);
    }
}
