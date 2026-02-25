package com.interview.designpattern.creational.singleton;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class SingletonReflectionProtect {

    public static SingletonReflectionProtect INSTANCE;
    public SingletonReflectionProtect() {

        //Prevent create via reflection
        if (INSTANCE !=null) {
          throw new AssertionError("Use getInstance() to obtain the instance.");
        }
    }

    public static SingletonReflectionProtect getInstance() {
        if (SingletonReflectionProtect.INSTANCE == null) {
            SingletonReflectionProtect.INSTANCE = new SingletonReflectionProtect();
        }

        return SingletonReflectionProtect.INSTANCE;

    }


    public void sayHello() {
        System.out.println("==============Hello World============: "+this.hashCode());
    }

    public static void main(String[] args) throws Exception {

        // 1. Normal way – returns the same instance

        SingletonReflectionProtect instance = SingletonReflectionProtect.getInstance();
        instance.sayHello();

        SingletonReflectionProtect instance2 = SingletonReflectionProtect.getInstance();
        instance2.sayHello();


        // Use Reflection way access to private constructor

        Constructor<SingletonReflectionProtect> ctor= SingletonReflectionProtect.class.getDeclaredConstructor();
        ctor.setAccessible(true); // by pass the private constructor

        // -----------------------------------------------------------------
        // 2. Use reflection to call the private constructor
        // -----------------------------------------------------------------

        // The constructor throws AssertionError – we have to catch it
        try {
            SingletonReflectionProtect instance3 = ctor.newInstance();
            instance3.sayHello();
        } catch (InvocationTargetException e) {
            // The AssertionError is wrapped – re-throw the cause for clarity
           e.printStackTrace();
           Throwable cause = e.getCause();
           if (cause instanceof AssertionError) {
               System.out.println("Constructor blocked us: " + cause);
           }
           else {
               throw e;
           }
        }


        // -----------------------------------------------------------------
        // 3. **Bypass the check** by clearing the static field first
        // -----------------------------------------------------------------

        Field field = SingletonReflectionProtect.class.getDeclaredField("INSTANCE");
        field.setAccessible(true);
        field.set(null, null); // null-out the static field

        SingletonReflectionProtect instance4 = SingletonReflectionProtect.getInstance();
        instance4.sayHello(); // Hello from Singleton@... (yet another!)

        System.out.println("instance1 == instance4"+ (instance==instance4));

    }
}
