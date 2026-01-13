package com.study.project.learning;

import java.util.*;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Testing {


    public static void main(String[] args) {

        Integer[] array = {1, 2, 3, 4, 5};

        String value = "34jbjbj1";

        Arrays.sort(array, Collections.reverseOrder());

        System.out.println(Arrays.toString(array));

        Arrays.sort(array, (a, b) -> b - a);

        System.out.println(Arrays.toString(array));

        Integer[] array1 = Arrays.stream(array)
                .sorted(Comparator.reverseOrder())
                .toArray(Integer[]::new);
        System.out.println(Arrays.toString(array1));

        String value2 = "34jbjbj1";

        int sum = value2.chars()
                .filter(Character::isDigit)
                .map(Character::getNumericValue)
                .sum();

        for (int i = value.length(); i > 0 ; --i) {
            System.out.print(value.charAt(i-1));
        }

        String reversed = new StringBuilder(value).reverse().toString();
        System.out.println(reversed);

        int[] arr = {10, 4, 7, 20, 15, 8, 3, 10, 3};

//        Arrays.sort(arr);
//
//        int i = arr[arr.length - 5];

        Arrays.stream(arr)
                .boxed()
                .collect(groupingBy(e -> e, counting()));


        System.out.println(extracted());

        System.out.println(countMatching());

        System.out.println(sortedList());
    }

    private static boolean extracted() {
        String s1 = "kesav";
        String s2 = "kesuv";

        if (s1.length() != s2.length())
            return false;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

//    IntStream.range(0, s1.length())
//            .allMatch(i -> s1.charAt(i) == s2.charAt(i));


    private static String countMatching() {
        String s1 = "Hello";
        String s2 = "worldllllll";

        Set<Character> set = new HashSet<>();
        Map<Character, Integer> map = new HashMap<>();

        for (char c : s1.toCharArray()) {
            set.add(c);
        }

        for (char c : s2.toCharArray()) {
            if (set.contains(c)) {
                map.put(c, map.getOrDefault(c,0) + 1);
            }
        }

        return map.toString();

    }

    public static boolean sortedList() {
        String[] value = {"8,3,7,5"};
        String[] values = {"2,1,5,4"};

        Set<Integer> set = new HashSet<>();

        Arrays.stream(value)
                        .flatMap(e -> Arrays.stream(e.split(",")))
                                .map(Integer::parseInt)
                                        .forEach(set::add);

        Arrays.stream(values)
                        .flatMap(e -> Arrays.stream(e.split(",")))
                                .map(Integer::parseInt)
                                        .forEach(set::add);


              List<Integer> list = set.stream()
                .sorted()
                .toList();

        System.out.println(list);
        return false;
    }
}
