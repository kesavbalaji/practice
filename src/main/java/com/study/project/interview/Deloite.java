package com.study.project.interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Deloite {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Apple", "Apple", "Sony", "Samsung", "Sony", "Sony");

        Map<String, Long> collect = list.stream()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

        System.out.println(collect);

    }
}
