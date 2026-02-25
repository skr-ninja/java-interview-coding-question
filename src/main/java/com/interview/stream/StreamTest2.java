package com.interview.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTest2  {
    public static void main(String[] args) {

        List<Person2> people = Arrays.asList(
                new Person2("Alice", 25, "Engineer", 85000),
                new Person2("Bob", 30, "Manager", 90000),
                new Person2("Charlie", 35, "Engineer", 80000),
                new Person2("Diana", 28, "Designer", 65000),
                new Person2("Eve", 32, "Manager", 95000)
        );

        List<String> name = people.stream()
                .filter(person2 -> person2.role().equals("Engineer"))
                .map(person2 -> person2.name()).toList();

        System.out.println(name);

        //people.stream().

        double salary = people.stream().mapToDouble(person2 -> person2.salary()).sum();
        System.out.println(salary);

        double salary1 = people.stream().
                map(person->person.salary()).
                reduce(0.0,(a,b) -> a+b);
        System.out.println(salary1);

        List<Integer> list= List.of(1,2,3,4,5,6,7,8,9);

       int sum1 =  list.stream().reduce(0,(a,b) -> a+b);
       System.out.println(sum1);
       int sum = list.stream().mapToInt(i -> i).sum();

       System.out.println(sum);


        Map<String,List<Person2>> groupByRole
                 = people.stream().collect(Collectors.groupingBy(Person2::role));

        System.out.println(groupByRole);


        groupByRole.forEach((k,v)->{
            System.out.println(k + v.stream().map(person2 -> person2.name()).toList());

        });


        Map<String,Double> averageSalary= people
                .stream()
                .collect(Collectors.groupingBy(Person2::role,Collectors.averagingDouble(Person2::salary)));

        System.out.println(averageSalary);

        double highestPaid = people.stream()
                .map(Person2::salary)
                .max(Double::compare).get();

        System.out.println(highestPaid);

        Optional<Person2> person2 = Optional.of(people.stream()
                .filter(p -> p.role().equals("Engineer")).max(Comparator.comparingDouble(Person2::salary)).get());
        System.out.println(person2);


        person2.ifPresent(p->System.out.println(p.name()  +":"+ p.salary()));

        Map<Boolean,List<Person2>> listMap
                  = people.stream().collect(Collectors.partitioningBy(p->p.age() <30));

        System.out.println(listMap);

       System.out.println("Under 30 : "+ listMap.get(true).stream().map(Person2::name).toList());

       System.out.println("Under 30 : "+ listMap.get(false).stream().map(Person2::name).toList());


        List<String> departments = Arrays.asList("Engineering", "Management", "Design");
        List<String> skills = Arrays.asList("Java", "Python", "React");


        List<String>allItems= Stream.of(departments,skills)
                .flatMap(List::stream).distinct().toList();

        System.out.println(allItems);

        String names= people.stream().map(Person2::name).collect(Collectors.joining(","));

        System.out.println(names);



        Optional<Person2> youngestManager= people.stream()
                .filter(p->p.role().equals("Manager"))
                .filter(person3 -> person3.salary() > 90000)
                .min(Comparator.comparingInt(Person2::age));

        System.out.println(youngestManager);


       // Find the average age of Engineers earning above the overall average salary.


       double avargeOverallSalary = people.stream().mapToDouble(Person2::salary).average().orElse(0.0);
       System.out.println(avargeOverallSalary);


       double highestEngineers = people.stream()
               .filter(a->a.role().equals("Engineer"))
               .filter(person3 -> person3.salary()>avargeOverallSalary)
               .mapToInt(Person2::age)
               .distinct()
               .average()
               .orElse(0.0);

       System.out.println(highestEngineers);


       Map<String ,Double> averageSalaryByRole= people.stream()
                .collect(Collectors.groupingBy(Person2::role,Collectors.averagingDouble(p->p.salary()/p.age())));

       System.out.println("====AverageSalaryByRole====="+averageSalaryByRole);

       String maxRole = averageSalaryByRole.entrySet()
                .stream().max(Map.Entry.comparingByValue()).get().getKey();
       System.out.println("==MaxRole: "+maxRole);

       double topSalary= averageSalaryByRole.get(maxRole);
       System.out.println("==TopSalary: "+topSalary);

       //=========================================================
       //  Serial Processing
       //========================================================

       long startTime = System.nanoTime();

       double sum11 = people.stream().mapToDouble(Person2::salary).sum();
       System.out.println(sum11);

       long serialTime = System.nanoTime()-startTime;

      // System.out.println("==endTime: "+serialTime);


       //=======================================================
       //  Parallel Processing
        // =========================================================

        startTime = System.nanoTime();

        double sum12= people.parallelStream().mapToDouble(Person2::salary).sum();
        System.out.println(sum12);
        long serialTime2 = System.nanoTime()-startTime;

        System.out.println("Serial: "+serialTime/1_000_000 +"ms");
        System.out.println("Parallel: "+serialTime2/1_000_000 +"ms");


        long endTime = System.nanoTime();


        //===============================================

        Random random = new Random();

        List<Employees>bigData= IntStream.range(0,100_100)
                .mapToObj(i-> new Employees("Emp"+i,
                        20 + random.nextInt(40),
                        List.of("IT", "HR", "Finance", "Sales").get(random.nextInt(4)),
                        50000 + random.nextDouble() * 60000,
                        List.of("NY", "Chicago", "Boston", "LA").get(random.nextInt(4)),
                        ""

                        )).toList();


       // System.out.println("==========="+bigData);


        List<Employees> employees = Arrays.asList(
                new Employees("Alice", 25, "IT", 70000, "New York","M"),
                new Employees("Alice", 25, "IT", 70000, "New York","M"),
                new Employees("Bob", 30, "HR", 60000, "Chicago","M"),
                new Employees("Charlie", 35, "IT", 85000, "New York","M"),
                new Employees("Diana", 28, "Finance", 75000, "Boston",""),
                new Employees("Eve", 32, "IT", 90000, "Chicago",""),
                new Employees("Frank", 40, "HR", 65000, "Boston",""),
                new Employees("Grace", 29, "Finance", 80000, "New York",""),
                new Employees("Heidi", 33, "IT", 95000, "Chicago","")

        );

        // Get names of all IT employees from Chicago.
        List<String> getByNameFrom= employees.stream()
                           .filter(emp->emp.department().equals("IT")
                           && emp.address().equals("Chicago"))
                .map(Employees::name).toList();

        System.out.println(getByNameFrom);


        // Calculate total and average salary of HR department.

        double hrSalary = employees.stream()
                .filter(employees1 -> employees1.department().equals("HR"))
                        .map(Employees::salary)
                        .reduce(0.0,(a,b)->a+b);

        System.out.println(hrSalary);

        double averageHrSalary= employees.stream()
                .filter(employees1 -> employees1.department().equals("HR"))
                .collect(Collectors.averagingDouble(Employees::salary));
        System.out.println(averageHrSalary);


        // Group employees by department and count them.


        Map<String ,Long> map =employees.stream()
                .collect(Collectors.groupingBy(Employees::department,Collectors.counting()));
        System.out.println(map);


        //Find the highest and lowest paid employee in IT.

        Employees highestIt= employees.stream()
                .filter(employees1 -> employees1.department().equals("IT"))
                .max(Comparator.comparing(Employees::salary)).get();

        System.out.println(highestIt);


        Employees lowestIt= employees.stream()
                .filter(employees1 -> employees1.department().equals("IT"))
                .min(Comparator.comparing(Employees::salary)).get();


        System.out.println(lowestIt);

        Map<Boolean,List<Employees>> age30AndOlder = employees.stream()
                //.map(Employees::name)
                .collect(Collectors.partitioningBy(employees1 ->employees1.age()>30));

           age30AndOlder.forEach((a,b)->{
               if(a){
                   System.out.println("Under 30 : "+b.stream().map(Employees::name).collect(Collectors.toList()));
               }
               else {
                   System.out.println(" 30+ : "+b.stream().map(Employees::name).collect(Collectors.toList()));               }
           });


           // Group by department, then by city, and list names.

        Map<String, Map<String, List<Employees>>> mapList =
                employees.stream()
                        .collect(Collectors.groupingBy(Employees::department,
                                Collectors.groupingBy(Employees::address)));

        System.out.println(mapList);

        //===========================================
        //7. Custom Collector (Hard)
        //Join all employee names in Finance into a comma-separated string.

        String namesJoining =employees.stream()
                .filter(employees1 -> employees1.department().equals("Finance"))
                .map(Employees::name)
                .collect(Collectors.joining(","));
        System.out.println(namesJoining);

        //==========================
        //Split each name into characters and get distinct letters used in all names.

        List<String> charNames = employees.stream()
                .map(Employees::name)
                .flatMap(s->s.toUpperCase().chars().mapToObj(c->(char)c+""))
                .sorted()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(charNames);

        //9. Parallel Stream + Reduce (Advanced)
        //Find the department with the highest total salary using parallel stream.

        Map<String, Double> mapNames = employees
                .parallelStream()
                .collect(Collectors.groupingBy(Employees::department, Collectors.summingDouble(Employees::salary)));

        System.out.println(mapNames);


        // longest name per department
        Map<String, Employees> longestNamePerDepartment =
                employees.stream()
                        .collect(Collectors.toMap(Employees::department
                                , Function.identity(), (e1, e2) -> e1.name().length() >= e2.name().length() ? e1 : e2));


        System.out.println(longestNamePerDepartment);

        longestNamePerDepartment.forEach((dep,emp)->{

            System.out.println(dep + " → " + emp.name() + "(" + emp.name().length() + ")" +" chars");

        });




        Map<String,List<Employees>> top2City=
                employees.stream()
                        .collect(Collectors.groupingBy(Employees::address,Collectors.collectingAndThen(
                                Collectors.toList(),
                                list2->list2.stream().sorted(Comparator.comparingDouble(Employees::salary).reversed())
                                        .limit(2)
                                        .toList()
                        )));


                  top2City.forEach((dep,emp)->{
                      System.out.println(" Department: " + dep);
                      System.out.println(" Employees: " + emp.stream().map(employees1 -> employees1.name()).toList());
                  });







        Employees emp1 = new Employees("Alice", 25, "IT", 70000, "New York","");
        Employees emp2 = new Employees("Alice", 25, "IT", 70000, "New York","");

        Map<Employees,Integer> map1=new HashMap<>();
        map1.put(emp1,1);
        map1.put(emp2,2);

        System.out.println(map1.get(emp1));
        System.out.println(map1.size());
        System.out.println(emp1.equals(emp2));
        System.out.println(emp1.hashCode()==emp2.hashCode());




        Map<String,Employees> listMap1=employees.stream()
                           .collect(Collectors.toMap(Employees::name
                                   ,Function.identity()
                                   ,(existing, replacement)->existing));

        System.out.println(listMap1);


    }


}
