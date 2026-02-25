package com.interview;

import com.interview.designpattern.creational.singleton.SingleTon;

public class TestSingleTone {

    public static TestSingleTone testSingleTone;

    private TestSingleTone() {
    }

    public static TestSingleTone getTestSingleTone() {
         if (testSingleTone == null) {
             synchronized (SingleTon.class) {
                 if (testSingleTone == null) {
                     testSingleTone = new TestSingleTone();
                 }
             }
         }
         return testSingleTone;
    }
}
