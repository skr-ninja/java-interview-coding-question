package sample2;

import com.interview.stream.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Sample2 {

    public static void main(String[] args) {


        Map<String, Employee> maxSalaryByDepartments = getEmployeesList()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                Optional::get)));
        System.out.println(maxSalaryByDepartments);


        Map<String, Optional<Employee>> maxSalaryByDepartment = getEmployeesList()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        System.out.println("=======" + maxSalaryByDepartment);


        // Count the Employee By Department


        Map<String, Long> countEmpByDepartment = getEmployeesList()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        System.out.println("===Count Employee By Department=" + countEmpByDepartment);


        // Average Salary By Department

        Map<String, Double> averageSalaryByDepartment = getEmployeesList()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));

        System.out.println("===Average Salary By Department=" + averageSalaryByDepartment);


        // Group By Length
        Map<Integer, List<String>> byLength = getEmployeesList().stream()
                .map(Employee::getName)
                .collect(Collectors.groupingBy(String::length));

        System.out.println("===Length Employee By Length=" + byLength);


        // Highest Average Salary  By Department


      Map.Entry<String,Double> map = getEmployeesList().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                )).entrySet().stream().max(Map.Entry.comparingByValue()).get();

        System.out.println("===Average Salary By Department= : " + map);

       // map.entrySet().stream().max(Map.Entry.comparingByValue()).ifPresent(System.out::println);


        String input = "banana";


        Map<Character,Long> mostFrequencyChar =  input.chars()
                                             .mapToObj(ch ->(char)ch)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(mostFrequencyChar);

        mostFrequencyChar.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue()).ifPresent(System.out::println);


        String str = "I love Java";

        /* Arrays.stream(str.split(" "))
                 .toList().stream()
                 .map(StringBuilder::new)
                 .forEach(System.out::println);
*/
        List<String> list = new ArrayList<>();
         for(String s : str.split(" ")){
             StringBuilder stringBuilder = new StringBuilder(s).reverse();
            // System.out.println(stringBuilder);
             //stringJoiner.add(stringBuilder);

             list.add(stringBuilder.toString());

         }

        System.out.println("============== : "+list.reversed().stream().collect(Collectors.joining(" ")));


         String reversedString = Arrays.stream(str.split(" "))
                 .map(s-> new StringBuilder(s).reverse().toString())
                 .collect(Collectors.collectingAndThen(
                         Collectors.toList(), l->{ Collections.reverse(l);
                             return String.join(" ", l);
                         }
                         ));

         System.out.println("=============: "+reversedString);

    }

    public static ArrayList<Employee> getEmployeesList() {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1l, "Sunil", 28, 4000, "F", "HR", "Blore", 2020));
        employees.add(new Employee(2l, "Rohan", 29, 3000, "F", "HR", "Hyderabad", 2015));
        employees.add(new Employee(3l, "Ramesh", 30, 10000, "M", "HR", "Chennai", 2014));
        employees.add(new Employee(4l, "Reetika", 32, 5001, "F", "HR", "Chennai", 2013));

        employees.add(new Employee(5l, "Rajni", 22, 6000, "F", "IT", "Noida", 2013));
        employees.add(new Employee(6l, "Karan", 27, 2000, "M", "IT", "Gurugram", 2017));
        employees.add(new Employee(7l, "Neeta", 26, 1000, "F", "IT", "Pune", 2016));
        employees.add(new Employee(8l, "Arapan", 23, 500, "M", "IT", "Trivandam", 2015));
        employees.add(new Employee(9l, "Abhilasha", 25, 900, "M", "IT", "Blore", 2010));
        return employees;
    }
}
