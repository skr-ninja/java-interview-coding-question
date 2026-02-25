package sample2;

import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class A2 extends A1 {


    public static void main(String[] args) {

        Stream<String> stream = Stream.of("hello", "world").filter(s -> s != null && !s.isEmpty());

        System.out.println(stream.findFirst());

        //stream.filter(x -> x.equals("hello")).forEach(System.out::println);

        List<List<String>> list = Arrays.asList(List.of("Hello"), List.of("Sunil"), List.of("Rathour"));

        List<String> list2 = list.stream().flatMap(Collection::stream).toList();
        System.out.println(list2);


        //Given a list of strings, group them by anagram sets.
        List<String> words = List.of("listen", "silent", "enlist", "rat",
                "tar", "art", "sunila", "alinus", "linusa");

        Map<String, List<String>> map = words
                .stream()
                .collect(Collectors.groupingBy(
                        word -> word.chars()
                                .sorted()
                                .mapToObj(c -> String.valueOf((char) c))
                                .collect(Collectors.joining())));
        //.collect(Collectors.groupingBy(Function.identity()));

        System.out.println(map);

        Map<String, List<String>> anagramGroups = words.stream()
                .collect(Collectors.groupingBy(
                        word -> word.chars()
                                .sorted()
                                .mapToObj(c -> String.valueOf((char) c))
                                .collect(Collectors.joining())));

        System.out.println(anagramGroups);


        Map<String, List<String>> map2 = words
                .stream()
                .collect(Collectors
                        .groupingBy(word -> word
                                .chars()
                                .sorted()
                                .mapToObj(c -> String.valueOf((char) c))
                                .collect(Collectors.joining())));


        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        System.out.println(map2);

        List<String> evenOddList = numbers.stream().map(x -> x % 2 == 0 ? "Even" : "Odd").toList();
        System.out.println(evenOddList);


        List<String> sentences = List.of("Java is fun", "Streams are powerful", "Java is powerful");

        Map<String, Long> countFrequency = sentences.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(countFrequency);


        List<Integer> nums = List.of(1, 2, 3, 2, 3, 4, 5, 3);

        Map<Integer, Long> countNumberMap = nums.stream()
                .collect(Collectors
                        .groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(f -> f.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        System.out.println(countNumberMap);

        Map<String, List<List<Integer>>> map1 = Map.of(
                "a", List.of(List.of(1, 2), List.of(3)),
                "b", List.of(List.of(4), List.of(5, 6))
        );

        List<Integer> lsit = map1.values().stream()
                .flatMap(List::stream)
                .flatMap(List::stream)
                .toList();

        System.out.println(lsit);

        Map<String, List<String>> l = words.stream().collect(Collectors.
                groupingBy(wor -> wor
                        .chars()
                        .sorted()
                        .mapToObj(ch -> String.valueOf((char) ch))
                        .collect(Collectors.joining())));

        System.out.println("reverse order :" + l);


        Map<String, List<String>> map3 = words
                .stream()
                .collect(Collectors.groupingBy(word -> {
                    char[] arr = word.toCharArray();
                    Arrays.sort(arr);
                    return new String(arr);
                }));

        System.out.println("======" + map3);


        Map<String, List<String>> map4 = words.stream().collect(Collectors.groupingBy(wordss -> wordss
                .chars()
                .mapToObj(ch -> (char) ch)
                .sorted(Comparator.comparing(String::valueOf))
                .map(String::valueOf)
                .collect(Collectors.joining())));


        System.out.println(map4);


        List<String> mobileNubmerList = List.of("9958511004", "9826446977", "9753428284");
        mobileNubmerList.stream()
                .map(s -> s.replaceAll("\\d(?=\\d{4})", "*"))
                .forEach(System.out::println);


        List<String> list2e = mobileNubmerList.stream()
                .map(num -> "*".repeat(num.length() - 4) + num.substring(num.length() - 4)).toList();
        System.out.println(list2e);

        List<Integer> numbersList = Arrays.asList(10, 20, 0, 5);

        List<Integer> result = numbersList.stream()
                .map(x -> {
                    try {

                        return 100 / x;
                    } catch (ArithmeticException e) {
                        System.out.println("Can not divide by zero");
                        return 0;
                    }
                }).toList();


        System.out.println(result);


        BlockingQueue<String> queue = new ArrayBlockingQueue<>(2) {
        };
    }

}
