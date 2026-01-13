package com.study.project.learning;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;

public class Testing4 {

    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 8};
        int k = 4;


        int length = arr.length;

        int window = 0;

        for (int i = 0; i < k; i++) {
            window = window + arr[i];
        }

        double maxAvg = (double) window / k;

        for (int i = k; i < length; i++) {
            window = window + arr[i] - arr[i - k];
            double avg = (double) window / k;
            maxAvg = Math.max(maxAvg, avg);
        }

        System.out.println(maxAvg);


        List<Integer> number = List.of(1, 2, 3, 3, 1, 5, 7, 7, 7);
        String string = number.stream()
                .collect(groupingBy(e -> e, counting()))
                .toString();

        System.out.println(string);


        List<String> values = List.of("Alex", "Rose", "Alex", "Rose", "Jack", "Bird");

        System.out.println(values.stream()
                .collect(groupingBy(e -> e, counting()))
                .toString());

        String s = "aabbcaaa";

        s.chars()
                .mapToObj(c -> (char) c)
                .collect(groupingBy(e -> e, counting()));


        int[] arr1 = {1, 2, 2, 3, 3, 3};

        Map<Integer, Long> collect3 = Arrays.stream(arr1)
                .boxed()
                .collect(groupingBy(e -> e, counting()));

        Map<Integer, Integer> freq = new HashMap<>();


        for (int num : arr1) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        System.out.println(freq);

        List<String> value1 = List.of("Alex", "Rose", "Alex", "Rose", "Jack", "Bird");

        List<String> list = value1.stream()
                .filter(e -> e.startsWith("A"))
                .map(String::toUpperCase)
                .toList();

        System.out.println(list);

        List<Integer> nums = Arrays.asList(1, 2, 2, 3, 4, 4, 4);

        Map<Integer, Long> collect = nums
                .stream()
                .collect(groupingBy(e -> e, counting()))
                .entrySet()
                .stream()
                .filter(r -> r.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println(collect);

        String str = "apple banana apple orange banana apple";

        Map<String, Long> collect1 = Arrays.stream(str.split(" "))
                .collect(groupingBy(e -> e, counting()));

        System.out.println(collect1);

        List<EmployeeDTO> list1 = Arrays.asList(
                new EmployeeDTO("A", "45", "30000"),
                new EmployeeDTO("B", "32", "50000"),
                new EmployeeDTO("C", "56", "45000")
        );

        EmployeeDTO employeeDTO = list1.stream()
                .max(Comparator.comparing(e -> e.getSalary()))
                .orElse(null);

        System.out.println(employeeDTO.getName() + "-" + employeeDTO.getSalary());


        List<Integer> a = Arrays.asList(1, 2, 3);
        List<Integer> b = Arrays.asList(3, 4, 5);

        List<Integer> collect2 = Stream.concat(a.stream(), b.stream())
                .distinct()
                .toList();


        String string1 = "success";

        Character c1 = string1.chars()
                .mapToObj(c -> (char) c)
                .collect(groupingBy(e -> e, counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        System.out.println(c1);

        List<String> list2 = Arrays.asList("A", null, "B", null, "C");

        List<String> list3 = list2.stream()
                .filter(Objects::nonNull)
                .toList();

        System.out.println(list3);

    }


}
