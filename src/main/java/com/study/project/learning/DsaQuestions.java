package com.study.project.learning;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.*;

public class DsaQuestions {

    public static void main(String[] args) {
        int[] nums = {1, 2, 2, 3, 3, 3};

        Map<Integer, Long> collect = Arrays.stream(nums)
                .boxed()
                .collect(groupingBy(
                        n -> n, counting()
                ));

        System.out.println(collect);

        String str = "aabbccc";

        Map<Character, Long> collect1 = str.chars()
                .mapToObj(c -> (char) c)
                .collect(groupingBy(e -> e, counting()));

        System.out.println(collect1);

        List<String> names = Arrays.asList("adam", "alex", "brian", "brad");

        // find names that start with 'a', uppercase them and collect
        List<String> result = names.stream()
                .filter(s -> s.startsWith("a"))
                .map(String::toUpperCase)
                .collect(toList());

        System.out.println(result); // [ADAM, ALEX]

        // sum of lengths
        int totalLen = names.stream().mapToInt(String::length).sum();
        System.out.println(totalLen);

        // grouping and counting
        Map<Character, Long> grouped = names.stream()
                .collect(groupingBy(s -> s.charAt(0), counting()));
        System.out.println(grouped); // {a=2, b=2}

        // reduce example - concatenate with commas
        String joined = names.stream().collect(joining(", "));
        System.out.println(joined);


        Map<Integer, Long> collect2 = Arrays.stream(nums)
                .boxed()
                .collect(groupingBy(r -> r, counting()));

    }
}
