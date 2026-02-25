package com.interview.java8;

import com.interview.stream.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LogAnalyzer {

    public static String findMostFrequentIP(List<String> ipList) {

        if (ipList == null || ipList.isEmpty()) {

            return null;

        }

        Map<String,Long> countOcc= ipList.stream()
                .map(line->line.substring(0, line.lastIndexOf(" ")))
                .collect(Collectors.groupingBy(ip->ip, Collectors.counting()));

        long maxCount = countOcc.values().stream()
                .mapToLong(Long::longValue).max().orElse(0L);

        String mostFreqIps = countOcc.entrySet().stream()
                .filter(x -> x.getValue() == maxCount)
                .map(Map.Entry::getKey).collect(Collectors.joining(","));


        return mostFreqIps;
    }


    public static void main(String[] args) {

        List<String> lines1 = Arrays.asList(
                "10.0.0.1 - GET 2020-08-24",
                "10.0.0.1 - GET 2020-08-24",
                "10.0.0.2 - GET 2020-08-20"
        );


        String line = "10.0.0.2 - GET 2020-08-20";

       String output = line.substring(0, line.lastIndexOf(" "));
       System.out.println(output);
       System.out.println(findMostFrequentIP(lines1));


       String a = "Tata";
       String b =a;
       a = "Birla";
       System.out.println(b);
        System.out.println(a);
    }
}
