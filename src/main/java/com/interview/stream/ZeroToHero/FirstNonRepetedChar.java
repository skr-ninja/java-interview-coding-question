package com.interview.stream.ZeroToHero;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepetedChar {

    public static void main(String[] args) {

        String str = "swiss";

        // first non Repeated
        Character ch = str.chars().mapToObj(c-> (char)c)
                .collect(Collectors.groupingBy(c->c, LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet().stream()
                .filter(characterLongEntry -> characterLongEntry.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);


        System.out.println(ch);


        // repeated char


        Character ch1 = str
                         .chars()
                         .mapToObj(c->(char)c)
                         .collect(Collectors.groupingBy(ch2->ch2,LinkedHashMap::new,Collectors.counting()))
                         .entrySet().stream()
                         .filter(charctorMap->charctorMap.getValue()>1)
                .map(value->value.getKey())
                .findFirst()
                .orElse(null);
        System.out.println(ch1);

    }
}
