package sample2;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class A1 {

   private void add(){
    System.out.println("super add");
    }
    static int totalMarks;

    public static void main(String[] args) {


        // first need spring-starter-actuter depemdu
        // application.prpe /


        // user name/
        // password  is validate auth serviice then the token
        // token comes to gatway  gatway valid the user valid on not
        // user is valid then go to appropricate microservce

        // springscurintu
        // jwt token dependcy

        //  userid,issuer,aud, tmie

        //A1 a = new A1();
      // a.add();


       String str =  "I Love Java Programming";

       String reverseSen= Arrays.stream(str.split(""))
               .reduce("",(a,b)->b+a);

       System.out.println(reverseSen);

       String reverse1 = Arrays.stream(str.split(" "))
               .map(s->new StringBuilder(s).reverse().toString())
               .collect(Collectors.joining(" "));

       System.out.println(reverse1);


       //
        String reverseSentence= Arrays.stream(str.split(" "))
                                     .collect(Collectors.collectingAndThen(Collectors.toList(),
                                             list->{
                                                 Collections.reverse(list);
                                         return String.join(" ", list);

                                     }));
        System.out.println(reverseSentence);


        List<Integer> duplicateList = List.of(1, 2, 3, 3, 4, 5, 4, 6, 6);

        HashSet<Integer> findDuplicateElement = new HashSet<>();

        Set<Integer> duplicateSet = duplicateList
                .stream()
                .filter(e -> !findDuplicateElement.add(e))
                .collect(Collectors.toSet());
        System.out.println("duplicate element : "+duplicateSet);



        Map<String,Long> countFrequencies =
                Arrays.stream(str.split(" "))
                        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(countFrequencies);


        String str2 = "Programming";

        Map<Character,Long> characterLongMap = str2.
                            chars()
                .mapToObj(cha ->(char)cha)
                .collect(Collectors.groupingBy(ch->ch,Collectors.counting()));
        System.out.println(characterLongMap);


        List<String> list = List.of("A", "B", "C", "A", "B","D", "F","E","A");

        Map<String,String> listTmap = list
                .stream()
                .collect(Collectors.toMap(Function.identity(),Function.identity(),
                        (a,b)-> a));

        System.out.println(listTmap);

        Map<String,List<String>> map = list.stream()
                   .collect(Collectors.groupingBy(Function.identity(),Collectors.toList()));

        System.out.println(map);

        Map<String,List<String>> map1 = list.stream().collect(Collectors.groupingBy(ch->ch));

        System.out.println(map1);


        List<Integer> l1 = List.of(1,2,3,3,4,4,5);
        List<Integer> l2 = List.of(1,2,3,5,7,8);

        List<Integer> mergedList = Stream.concat(l1.stream(),l2.stream())
                .distinct().toList();

        System.out.println(mergedList);

        int max = l1.stream().max(Integer::compare).get();
        System.out.println(max);
        int min = l1.stream().min(Integer::compare).get();
        System.out.println(min);


        // filter name

        List<String> ascOrder = list.stream().sorted(String::compareToIgnoreCase).toList();
        System.out.println(ascOrder);


        String inputStr = "Sunilrete";

        Character ch = inputStr
                           .chars()
                           .mapToObj(ch1 -> (char)ch1)
                           .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new
                                   ,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(v->v.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);
        System.out.println(ch);


        String str1 = "The quick brown fox jumps over the lazy dog";
        String str3 = "Hello World";

        System.out.println("\"" + str1 + "\" is a pangram: " + checkIfPangram(str1));

        printWithoutNumber1To100();

        int [] arr1 = {1,2,3,4,0};

        System.out.println(missingNumberInArray(arr1));


        rotateArray(arr1,3);

        System.out.println(Arrays.toString(arr1));

    }

    public static boolean checkIfPangram(String str) {
        str = str.toLowerCase();
        HashSet<Character> seen = new HashSet<>();
        for (char c : str.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                seen.add(c);
            }
        }

        return seen.size() == 26;
    }

     public static void printWithoutNumber1To100(){
         int start = 'a'/'a';
         int end = 'd';

         for(int i =start; i<=end; i++){
             System.out.println("============="+i);
         }
     }


    public static int missingNumberInArray(int[] arr) {
        int n = arr.length;
        int totalSum = n * (n + 1) / 2;
        int arrSum = Arrays.stream(arr).sum();
        int missingNumber = totalSum - arrSum;
        System.out.println("Missing Number :" + missingNumber);

        return missingNumber;
     }

    public static void rotateArray(int[] nums, int k) {
        // first we calculate the length
        int n = nums.length;
        k = k % n; // handle k>n

        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }


    public static void reverse(int[] arr, int left, int right) {

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static void rotateArray1(int[] arr, int k) {
        int n = arr.length;
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            temp[(i + k) % 2] = arr[i];
        }

        System.arraycopy(temp, 0, arr, 0, n);
    }

}
