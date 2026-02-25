package com.interview.oops.upcastingdowncasting;

public class UpcastingMain {

    public static void main(String[] args) {

        // UP casting (Casting a subclass object it's to parent type
        Animal animal = new Dog(); //Upcasting
        animal.makeSound(); // allowed
        //animal.bark(); // not allowed

        System.out.println(animal);

        // DownCasting
        Animal animal2 = new Dog(); // Upcasting

        Dog dog = (Dog) animal2; // Down-casting
        dog.bark();

        Animal animal3 = new Animal();
        Dog dog2 = (Dog) animal3;
        dog2.bark();
    }
}
