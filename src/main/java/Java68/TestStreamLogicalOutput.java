package Java68;

import java.util.*;
import java.util.stream.Collectors;

public class TestStreamLogicalOutput {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 2, 3, 5,3);

        int sum = list.stream().reduce(0,Integer::sum);
        System.out.println(sum);

        Set<Integer> hashSet = new HashSet<>();

        List<Integer> duplicateElement = list.stream()
                                             .filter(x->!hashSet.add(x)).collect(Collectors.toList());

        System.out.println(duplicateElement);



        String str = "swiss";

        str.chars()
                .mapToObj(ch -> (char)ch)
                .collect(Collectors.groupingBy(ch->ch,LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst().ifPresent(System.out::println);


        List<SunilEmp> sunilEmpList = Arrays.asList(new SunilEmp("Sunil",40000)
                ,new SunilEmp("Ram",25000)
               ,new SunilEmp("Seeta",50000)
               ,new SunilEmp("Sunil",55000)
               ,new SunilEmp("Sunil2",50000));


        // Find The Second-Highest Salary
        Optional<Double> secondHighestSalary = sunilEmpList
                .stream()
                .distinct()
                .map(SunilEmp::getSalary)
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(secondHighestSalary.get());

        // Get All Employees that salary





    }
}
