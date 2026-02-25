package sample2;

import java.util.*;
import java.util.stream.Collectors;

public class Sample3 {

    public static void main(String[] args) {

        // student List  student class list of markse and five subjecet

        Student student = new Student(1L,"Sunil",60,89,90,34,67);

        Student student1 = new Student(2L,"Ram",60,70,90,34,67);

        Student student2 = new Student(3L,"Shayam",60,60,90,34,67);

        Student student3 = new Student(4L,"Seeta",60,56,90,30,67);


        List<Student> students = Arrays.asList(student,student1,student2,student3);

        for (int i = 0; i < students.size(); i++) {

        }

        List<Integer> list = Arrays.asList(1,2,3,4,2,6,6,7,8,9);
        list.stream().distinct().forEach(System.out::println);


        List<String> list1= Arrays.asList(null,"sunil","test", null,"send");
        List<String> removeNull = list1.stream().filter(x -> x != null).toList();
        System.out.println(removeNull);

        //int totalMarks = list.stream().mapToInt(x -> x/0).sum();






    }
}
