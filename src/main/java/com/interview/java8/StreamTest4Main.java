package com.interview.java8;

import com.interview.stream.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class StreamTest4Main {

    public static void main(String[] args) {

       String s= "hello world";

        Map<Character, Long> map = s.replaceAll(" ", "").chars()
                .mapToObj(ch-> (char)ch)
                .collect(Collectors.groupingBy(c->c,Collectors.counting()));

        System.out.println(map);


        List<String> list = Arrays.asList("Sunil", "ramesh","mohan kumar rathor","tom alter");


        String longestString = list.stream().max(Comparator.comparing(String::length)).get();
        System.out.println(longestString);




        List<Employee> higestSalaryList = getEmployees().stream()

                .max(Comparator.comparing(Employee::getSalary)).stream().toList();

        System.out.println(higestSalaryList);


        Map<String,List<Employee>> byDepartmentList= getEmployees()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println(byDepartmentList);

        Map<String,Double> byTotalSalaryByDepart= getEmployees().stream()
                                   .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)));

        System.out.println(byTotalSalaryByDepart);

    }


    public static List<Employee> getEmployees() {
        List<Employee> employees = Arrays.asList(new Employee(1l, "Sunil", 39, 600000.55, "M", "IT", "Gurgaon", 2025)
                , new Employee(2l, "Rahul", 40, 700000, "M", "IT", "Indore", 2024)
                , new Employee(3l, "Geeta", 45, 50000, "F", "HR", "Banglore", 2023)
                , new Employee(4l, "Marry", 30, 80000, "F", "HR", "Gurgaon", 2025));

        return employees;
    }
}
