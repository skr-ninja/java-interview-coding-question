package com.test;

import com.interview.stream.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test11 {

    public static void main(String[] args) {

        List<Employeee> employees = List.of(
                new Employeee(1, "Alice", "HR", 65000),
                new Employeee(2, "Bob", "Finance", 85000),
                new Employeee(3, "Charlie", "IT", 95000),
                new Employeee(4, "David", "Finance", 90000),
                new Employeee(5, "Sunil", "IT", 100000),
                new Employeee(6, "Eva", "HR", 72000));


        String s1 = "lnuis";
        String s2 = "sunil";

        char [] ch = s1.toCharArray();
        char [] ch2 = s2.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(ch2);

        if (Arrays.equals(ch, ch2)) {
            System.out.println("=======is Anagram======");
        }


        long vowelSCount = s1.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) !=-1).count();
        System.out.println(vowelSCount);

        //=========================================================
       // top 3 salary by department
        //==========================================================

        Map<String,List<Employeee>>  topThreeEmpSalaryVieDepartment=

                  employees
                          .stream()
                          .collect(Collectors.groupingBy(Employeee::getDepartment,Collectors.collectingAndThen(
                                  Collectors.toList(),list->list
                                          .stream()
                                          .sorted(Comparator.comparingDouble(Employeee::getSalary).reversed())
                                          .limit(3).collect(Collectors.toList())
                          )
                          ));

        System.out.println(topThreeEmpSalaryVieDepartment);


        List<Employeee> byNameAge = employees.stream().sorted(Comparator.comparing(Employeee::getName).thenComparing(Employeee::getDepartment)).toList();
        System.out.println(byNameAge);


    }
}
