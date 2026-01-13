package com.study.project.learning;

import java.util.*;

public class Testing1 {

    public static void main(String[] args) {
        String[] arr = {"a","b","c","d"};
        for(int i=0;i<=arr.length;i++) {
            System.out.println(arr[i]);
        }

        Map<String, Integer> m1 = new HashMap<>();
        m1.put("1", 101);
        m1.put("2", 102);
        m1.put("3", 103);
        m1.put("4", 104);
        List<String> studentRoll = new ArrayList<String>();
        studentRoll.add("1");
        studentRoll.add("2");
        studentRoll.add("5");

        for (String roll : studentRoll) {
            if (m1.containsKey(roll)) {
                System.out.println(m1);
            }

        }

        String[] value = {"8,3,7,5"};
        String[] values = {"2,1,5,4"};

        Set<Integer> set = new HashSet<>();

// Split and add all numbers from first array
        Arrays.stream(value)
                .flatMap(v -> Arrays.stream(v.split(",")))
                .map(Integer::parseInt)
                .forEach(set::add);

// Split and add all numbers from second array
        Arrays.stream(values)
                .flatMap(v -> Arrays.stream(v.split(",")))
                .map(Integer::parseInt)
                .forEach(set::add);

// Convert to sorted list
        List<Integer> sorted = set.stream()
                .sorted()
                .toList();

        System.out.println(sorted);


    }

}
