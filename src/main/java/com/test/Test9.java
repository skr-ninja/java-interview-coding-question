package com.test;

import com.interview.stream.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test9 {


    List<Employeee> employees = List.of(
            new Employeee(1, "Alice", "HR", 65000),
            new Employeee(2, "Bob", "Finance", 85000),
            new Employeee(3, "Charlie", "IT", 95000),
            new Employeee(4, "David", "Finance", 90000),
            new Employeee(5, "Sunil", "IT", 100000),
            new Employeee(6, "Eva", "HR", 72000));

    public static void main(String[] args) {

       // id,name,salary,department


        List<Employeee> employees = List.of(
                new Employeee(1, "Alice", "HR", 65000),
                new Employeee(2, "Bob", "Finance", 85000),
                new Employeee(3, "Charlie", "IT", 95000),
                new Employeee(4, "David", "Finance", 90000),
                new Employeee(5, "Sunil", "IT", 100000),
                new Employeee(6, "Eva", "HR", 72000));


        Map<String, Double> averageSalaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employeee::getDepartment, Collectors.averagingDouble(Employeee::getSalary)));

        System.out.println(averageSalaryByDepartment);

        List<Employeee> employees1 = employees.stream()
                .sorted(Comparator.comparing(employeee -> employeee.getName().length())).toList();


        averageSalaryByDepartment.entrySet().stream().filter(e -> e.getValue() > 0).forEach(e -> {
            if (e.getValue() > 70000) {
                System.out.println("Salary department wise 70 ===========: " + e.getValue());
            }
        });

        System.out.println(employees1);
       // 3 department

      //


        Map<String, Long> byCountEmpViaName = employees.stream()
                                                       .collect(Collectors
                                                       .groupingBy(Employeee::getDepartment, Collectors.counting()));

        System.out.println("==========Count Employee By Name : "+byCountEmpViaName);


        List<Integer> numberList = Arrays.asList(1, 2, 3, 4, 5);

        numberList.stream().reduce(Integer::sum).ifPresent(System.out::println);

        int sum = numberList.stream().reduce(0, (a, b) -> a + b);
        System.out.println(sum);





     // getAverageSalaryByDepartment(employees);

 /*
       Hasmap

               hasmap.put(k,V)

                  hashfunction


                          twoo

                          samecode


                                  A to B

                trasnfer money a to b 500



            Seri




         usi   */




    }


    public Map<String, Double> getAverageSalaryByDepartment(List<Employeee> employees) {

        Map<String, Double> averageSalaryByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employeee::getDepartment, Collectors.averagingDouble(Employeee::getSalary)));

        return averageSalaryByDepartment;
    }





}
