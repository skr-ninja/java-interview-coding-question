package Java68;


import java.util.HashMap;
import java.util.Map;

public class TestLogicalOutput {

    public static void main(String[] args) {

        Map<String, Integer> hashMap = new HashMap<>();
        String s1 = "Mahesh";
        String s2 = new String("Mahesh");
        hashMap.put(s1,20);
        hashMap.put(s2,30);

        System.out.println(hashMap.size());
        System.out.println(hashMap.get(s1).hashCode());
        System.out.println(hashMap.get(s2).hashCode());

        HashMap<String,Integer> hashMap2 = new HashMap<>();
        hashMap2.put(new U1("Mahesh").toString(),20);
        hashMap2.put(new U1("Mahesh").toString(),20);

        System.out.println("Custom User Output : "+hashMap2.size());
    }
}
