package com.test3;

import com.interview.stream.Employee;
import com.interview.stream.Employees;
import com.test.Employeee;

import java.util.*;
import java.util.stream.Collectors;

public class UTest {

    public static void main(String[] args) {
        String s = "Apple,Graps,Banana,ram";

        // using lamda
        String sorted = Arrays.stream(s.split(","))
                //.map(String::trim) // remove extra spaces
                .sorted((a,b)->a.compareToIgnoreCase(b)) // sort alphabetically, ignoring case
                .collect(Collectors.joining(", ")); // join back with commas

        System.out.println(sorted);


        String sorted1 = Arrays.stream(s.split(","))
                .sorted(String::compareToIgnoreCase)
                .collect(Collectors.joining(", "));

        System.out.println(sorted1);




        List<Employees> employees = List.of(
                new Employees("Alice", 25, "IT", 70000, "New York","M"),
                new Employees("Alice", 25, "IT", 70000, "New York","M"),
                new Employees("Bob", 30, "HR", 60000, "Chicago","M"),
                new Employees("Charlie", 35, "IT", 85000, "New York","M"),
                new Employees("Diana", 28, "Finance", 75000, "Boston","F"),
                new Employees("Eve", 32, "IT", 90000, "Chicago","F"),
                new Employees("Frank", 40, "HR", 65000, "Boston","F"),
                new Employees("Grace", 29, "Finance", 80000, "New York","F"),
                new Employees("Heidi", 33, "IT", 95000, "Chicago","M")

        );


        // Find list of employees whose name starts with alphabet A
        List<Employees> startWithA =employees.stream()
                               .filter(e->e.name().startsWith("A"))
                          .toList();

        System.out.println(startWithA);

        // Group The employees By Department Names


        Map<String, List<Employees>> map = employees.stream()
                .collect(Collectors.groupingBy(Employees::department));


        System.out.println(map);

        // Find the total count of employees using stream


        long totalcount = employees.stream().count();
        System.out.println(totalcount);


        // Find the total count of employees using stream

        Optional<Employees> maxAge = employees.stream().max(Comparator.comparing(Employees::age));

        System.out.println(maxAge.get());


        //  Find all department names


        Set<String> allDepartmentNames = employees.stream()
                .map(Employees::department)
                .collect(Collectors.toSet());

        System.out.println(allDepartmentNames);


        // Find the count of employee in each department

        Map<String,Long> departmentCount = employees.stream()
                //.map(Employees::department)
                .collect(Collectors.groupingBy(Employees::department,Collectors.counting()));

        System.out.println(departmentCount);

       // Find the list of employees whose age is less than 30

        List<Employees> findTheAge = employees.stream()
                .filter(e->e.age()<30)
                .toList();

        System.out.println(findTheAge);

        //Find the list of employees whose age is in between 26 and 31

        List<Employees> ageGreater26And31 = employees.stream()
                .filter(employees1 -> employees1.age()>26 && employees1.age()<=31).toList();
        System.out.println(ageGreater26And31);

        // Find the average age of male and female employee

          Map<String ,Double> averageAgeByMale=employees.stream()
                  //.map(Employees::age)
                  .collect(Collectors.groupingBy(Employees::gender,Collectors.averagingDouble(Employees::age)));


          System.out.println(averageAgeByMale);

          //Find the department who is having maximum number of employee


        Map.Entry<String,Long> findTheDepartmentMaxEmployee = employees
                 .stream()
                .collect(Collectors.groupingBy(Employees::department,Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get();

        System.out.println(findTheDepartmentMaxEmployee);


       // Find the Employee who stays in Delhi and sort them by their names

        List<Employees> listOfEmp = employees.stream()
                .filter(employees1 -> employees1.address().equals("New York"))
                .sorted(Comparator.comparing(Employees::name)).toList();
        System.out.println(listOfEmp);

        //Find the average salary in all departments


        Map<String,Double> findTheAverageSalary =employees.stream()
                .collect(Collectors.groupingBy(Employees::department,Collectors.averagingDouble(Employees::salary)));

        System.out.println(findTheAverageSalary);


        // Find the highest salary in each department


        Map<String,Optional<Employees>> highestSalary =employees
                .stream()
                .collect(Collectors.groupingBy(Employees::department
                        ,Collectors.minBy(Comparator.comparing(Employees::salary))));

        System.out.println(highestSalary);



        // Find the list of employee and sort them by their salary


        List<Employees>sortedBySalary = employees.stream().sorted(Comparator.comparing(Employees::salary)).toList();

        System.out.println(sortedBySalary);


        Employees sortedBySalary1 = employees
                                  .stream()
                                  .sorted(Comparator.comparing(Employees::salary).reversed())
                                  //.distinct()
                                  .skip(1)
                                  .findFirst().get();


        System.out.println(sortedBySalary1);



        List<String> list = Arrays.asList("A","B","B","D","D","F","G","H");

        List<String> removeduplicate = list.stream().distinct().collect(Collectors.toList());
        System.out.println(removeduplicate);


    }







}
