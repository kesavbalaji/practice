package com.study.project.learning;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Testing10 {

    public static void main(String[] args) {


        // find the first repeating character.
        String string = "programming";

        Character c1 = string.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println(c1);

        // Left rotate by position 1


        int[] arr = {1, 2, 3, 4, 5};

        int[] array = IntStream.range(0, arr.length)
                .map(i -> (i == arr.length - 1 ? arr[0] : arr[i + 1]))
                .toArray();


        System.out.println(Arrays.toString(array));

        // rotate by right

        int[] arr1 = {1, 2, 3, 4, 5};

        int[] array1 = IntStream.range(0, arr1.length)
                .map(i -> (i == 0 ? arr1[arr1.length - 1] : arr1[i - 1]))
                .toArray();

        System.out.println(Arrays.toString(array1));

        int[] arr2 = {1,2,3,4,5,6,7,8,9,10};

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Map<Boolean, List<Integer>> collect1 = list.stream()
                .collect(Collectors.partitioningBy(e -> e % 2 == 0));

        Map<Boolean, List<Integer>> collect = Arrays.stream(arr2)
                .boxed()
                .collect(Collectors.partitioningBy(e -> e % 2 == 0));


        String s = "I can code well";

        Arrays.stream(s.split(" "))
                .filter(word -> word.chars()
                        .distinct()
                        .count() != word.length())
                .forEach(System.out::println);
    }
}