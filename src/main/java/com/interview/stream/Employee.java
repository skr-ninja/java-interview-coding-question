package com.interview.stream;

import java.util.*;
import java.util.stream.Collectors;

public class Employee {
    Long id;
    String name;
    int age;
    double salary;

    public void setSalary(double salary) {
        this.salary = salary;
    }

    String department;
    String gender;
    String city;
    int yearOfJoining;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getGender() {
        return gender;
    }

    public String getCity() {
        return city;
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    public Employee(Long id, String name, int age, double salary, String department) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.department = department;

    }

    public  Employee(Long id, String name, int age, double salary, String gender,String department, String city,int yearOfJoining) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.city = city;
        this.gender = gender;
        this.department = department;
        this.yearOfJoining = yearOfJoining;

    }


    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}


 class EmployeeRepository{

    ArrayList<Employee> employees = new ArrayList<>();

     public static void main(String[] args) {
         EmployeeRepository repo = new EmployeeRepository();
         List<Employee> employees = repo.getEmployees();

         employees.stream()
                 .filter(emp->emp.age >= 30 && emp.department.equals("IT"))
                 .forEach(emp->System.out.println(emp.name));

         System.out.println(" Top 3 employees sorted by salary");

         employees.stream()
                 .sorted(Comparator.comparingDouble(Employee::getSalary)
                         .reversed())
                 .limit(3)
                 .forEach(emp->System.out.println(emp.name));

         System.out.println(" Skip first two employees sorted by salary");

        List<Employee> remaining= employees.stream().skip(2).toList();
        System.out.println(remaining.toString());

        // using lambda
         List<Employee> employees2 = employees
                                     .stream()
                                     .sorted((e1,e2)->Integer.compare(e1.age, e2.age)).toList();

         System.out.println("Using Lamda : \n"+employees2.toString());

        // sort by age using Comparator.comparing
         List<Employee> sortByAge= employees.stream().sorted(Comparator.comparing(Employee::getAge)).collect(Collectors.toList());

         System.out.println("Using Comparator :\n"+sortByAge.toString());
         List<Employee>sortByDesendinOrder= employees.stream().sorted(Comparator.comparing(Employee::getAge).reversed()).toList();

         System.out.println("Sort by desending order :\n "+sortByDesendinOrder.toString());


         Map<String,List<Employee>> map = employees.stream()
                 .collect(Collectors.groupingBy(Employee::getDepartment
                         ,Collectors.collectingAndThen(Collectors.toList()
                                 , list->list.stream()
                                         .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                         .limit(3).collect(Collectors.toList())
                         )
                 ));

         System.out.println("=================Printed=top 3 Employee Salary Department Wise=====================================");
         for(Map.Entry<String, List<Employee>> entry: map.entrySet()){
             System.out.println("Department "+entry.getKey());

             for(Employee employee: entry.getValue()){
                 System.out.println(employee.toString());
             }
         }


         System.out.println("============Group the Employees by city.===========================");

         Map<String, List<Employee>> groupByCity= employees.stream().
                 collect(Collectors.groupingBy(Employee::getCity));

         groupByCity.forEach((k,v)->{
             System.out.println("City : "+k);
             v.forEach(emp->System.out.println(emp.toString()));
         });



         System.out.println("============Group the Employees by Age.===========================");


       Map<Integer,List<Employee>>groupByAge= employees.stream().collect(Collectors.groupingBy(Employee::getAge));
       groupByAge.forEach((k,v)->{
           System.out.println("Age : "+k);
           v.forEach(emp->System.out.println(emp.toString()));
       });


       System.out.println("===========male and female employees present in the organization.===========================");

       Map<String, Long> maleAndFemale = employees.stream().
               collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));

       System.out.println(maleAndFemale);

       System.out.println("======Find the count of male and female present in each department===========");

       Map<String,Map<String,Long>> countEachDepartmentVise=
                employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.groupingBy(Employee::getGender,Collectors.counting())));

         System.out.println("Count Department Wise : "+countEachDepartmentVise);

         System.out.println("===============Names of all departments in the organization ===============");

         List<Employee>nameOfAllDistnict= employees.stream().distinct().collect(Collectors.toList());

         nameOfAllDistnict.forEach(emp->System.out.println(emp.toString()));


         System.out.println("==============Print employee details whose age is greater than 28 in the organisation. ==============");

         List<Employee>listOfAge= employees.stream().filter(emp->emp.age >= 28).collect(Collectors.toList());
         System.out.println("===List Of Age==="+listOfAge);



         System.out.println("=============Find maximum age/oldest of employee in the organisation.===========");

         OptionalInt maxAge = employees.stream().mapToInt(Employee::getAge).max();

           if(maxAge.isPresent()){
               System.out.println("Maximum age : "+maxAge.getAsInt());
           }

           System.out.println("========Average age of Male and Female Employees in the organisation======");

           Map<String,Double> averageAgeOfMap= employees.stream()
                   .collect(Collectors.groupingBy(Employee::getGender,
                           Collectors.averagingInt(Employee::getAge)));


           System.out.println("AverageAgeOfMap : "+averageAgeOfMap);


           System.out.println("=============Print Average age of Male and Female Employees in each department.");

           Map<String,Map<String,Double>> listMap= employees.stream()
                   .collect(Collectors.groupingBy(Employee::getDepartment
                           ,Collectors.groupingBy(Employee::getGender
                                   ,Collectors.averagingInt(Employee::getAge))));

           listMap.forEach((k,v)->{
               System.out.println("Department : "+k);
               v.forEach((dept,gender)->System.out.println(dept +" "+gender.toString()));
           });


           System.out.println("====Print the number of employees in each department.=====");

           Map<String,Long> departmentViseEmp = employees.stream()
                   .collect(Collectors.groupingBy(Employee::getDepartment ,Collectors.counting()));

           System.out.println(departmentViseEmp);



         System.out.println("===Find The Senior Employee.=====");

         Optional<Employee> seniorEmp= employees.stream().sorted(Comparator.comparing(Employee::getYearOfJoining)).findFirst();

         System.out.println(seniorEmp.get());

         System.out.println("==========================Find longest serving employee in each department\n");


         Map<String,Optional<Employee>> longestEmp = employees.stream().
                 collect(Collectors.groupingBy(Employee::getDepartment,Collectors.minBy(Comparator.comparing(Employee::getYearOfJoining))));

          longestEmp.forEach((k,v)->{
              System.out.println("Department : "+k + "\n Employee : "+v.get());
          });
         //System.out.println(longestEmp);


         System.out.println("=====================Find average age of gender in each department.");



        Map<String,Map<String,Double>> averageAgeList= employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment,
                 Collectors.groupingBy(Employee::getGender,Collectors.averagingInt(Employee::getAge))));


        averageAgeList.forEach((k,v)->{
            System.out.println("Department :"+ k);

            v.forEach((dept,gender)->System.out.println(dept +" "+gender.toString()));
        });


        System.out.println("==========================Find youngest female employee in the organisation.");


        Optional<Employee>findestyoungestFemale= employees.stream().
                filter(employee -> employee.getGender().equals("F")).min(Comparator.comparing(Employee::getAge));

        System.out.println(findestyoungestFemale);


        System.out.println("============Find the youngest employee in each department=============");


        Map<String,Optional<Employee>>findestEmploy= employees.stream().
                collect(Collectors.groupingBy(Employee::getDepartment,
                               Collectors.minBy(Comparator.comparing(Employee::getAge))));

        System.out.println(findestEmploy);



         System.out.println("============Find the Top 3 employee Salary By Department=============");

         Map<String,List<Employee>> top3SalaryDepartment = employees
                 .stream()
                 .collect(Collectors.groupingBy(Employee::getDepartment,
                         Collectors.collectingAndThen(
                         Collectors.toList(),empList->empList.stream()
                                         .sorted(Comparator
                                                 .comparingDouble(Employee::getSalary)
                                                 .reversed())
                                         .limit(3)
                                         .collect(Collectors.toList())
                 )));


         top3SalaryDepartment.forEach((k,v)->{
             System.out.println("Department :"+ k);

             v.forEach(emp->System.out.println(emp.toString()));
         });

         Map<String, List<Employee>> top4 = employees
                 .stream()
                 .collect(Collectors.groupingBy(Employee::getDepartment,
                         Collectors.collectingAndThen(Collectors.toList(),
                                 empList1 -> empList1
                                         .stream()
                                         .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                         .limit(4)
                                         .collect(Collectors.toList())
                         ) // Correctly placed closing parenthesis
                 )); // Semicolon at the end of the entire statement



         Map<String,List<Employee>> map23=employees
                 .stream()
                         .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.collectingAndThen(
                                Collectors.toList(),emplist->emplist
                                         .stream()
                                         .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                         .limit(4)
                                         .toList()


                         )));




         System.out.println("==================Employees whose age is greater than 25 and less than 25");


         Map<Boolean,List<Employee>> partitionEmployeesByAge = employees
                  .stream()
                  .collect(Collectors.partitioningBy(e->e.getAge()> 30));

          Set<Map.Entry<Boolean,List<Employee>>> entrySet = partitionEmployeesByAge.entrySet();

          entrySet.forEach(e->{
              System.out.println(e.getKey());
               if(Boolean.TRUE.equals(e.getKey())){
                   e.getValue().forEach(emp->System.out.println(emp.toString()));
               }

          });


          System.out.println("============Sorting a Stream by age and name fields.============");

          List<Employee>sortingList =employees.stream()
                  .sorted(Comparator.comparing(Employee::getName).thenComparing(Employee::getAge)).toList();


          System.out.println(sortingList);


         List<Employee> salaryGreterThen5000 = employees
                 .stream().filter(emp -> emp.getSalary() > 5000).collect(Collectors.toList());


         System.out.println("=================salaryGreterThen5000==========="+salaryGreterThen5000);


         List<Employee>salaryIncrease10PercentUsingPeek =
                 employees.stream()
                         .peek(employee -> employee.setSalary(employee.getSalary()+employee.getSalary()*0.1)).collect(Collectors.toList());

         System.out.println("===============salaryIncrease10PercentUsingPeek============"+salaryIncrease10PercentUsingPeek);


         //Using Peek
           List<Employee> salaryIncrease10Percent = employees
                        .stream().map(employee ->{
                          employee.setSalary(employee.getSalary() + employee.getSalary() * 0.1);
                          return employee;
                        }).collect(Collectors.toList());

         System.out.println("=================salaryIncrease10Percent==========="+salaryIncrease10Percent);



         List<Employee>lt=employees.stream().map( emp->{
              emp.setSalary(emp.getSalary()+emp.getSalary()*0.1);
             return emp;
         }).toList();



         // top 5 employee by department wise

         Map<String, List<Employee>> top5ByDepartment =
                 employees.stream()
                         .collect(Collectors.groupingBy(Employee::getDepartment,
                                 Collectors.collectingAndThen(Collectors.toList(),
                                         employees1 -> employees1
                                                 .stream()
                                                 .sorted(Comparator.comparing(Employee::getSalary).reversed())
                                                 .limit(5)
                                                 .collect(Collectors.toList()))));


         System.out.println(top5ByDepartment);


         // Oldest Employee

         Optional<Employee> employee =employees.stream().max(Comparator.comparing(Employee::getAge));

         System.out.println("======oledest===Age=========="+employee.get());


         // how to get number of employee by gender


         Map<String,Long> ageWise= employees.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));

         System.out.println("================"+ageWise);


     }


     public  ArrayList<Employee> getEmployees(){
       /* Employee emp1=new Employee(1l,"Sunil",35,400000,"IT");
        Employee emp2=new Employee(2l,"Ram",18,300000,"HR");
        Employee emp3=new Employee(3l,"Reetika",23,200000,"Finance");
        Employee emp4=new Employee(4l,"Karan",30,100000,"IT");
        Employee emp5=new Employee(5l,"Rohan",25,250000,"IT");
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);
        employees.add(emp4);
        employees.add(emp5);*/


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


