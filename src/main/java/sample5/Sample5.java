package sample5;

import java.util.Arrays;
import java.util.List;

public class Sample5 {

    public  static void main(String[] args) {


        List<Integer> list = Arrays.asList(1,2,3,4,1,2);

         list.stream().distinct().forEach(System.out::println);

        //Reverse the string
        //input: sunil
       // output: linus

        String s = "sunil";

        StringBuilder stringBuilder = new StringBuilder(s).reverse();
        System.out.println(stringBuilder);
    }
}
