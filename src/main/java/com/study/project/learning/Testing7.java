package com.study.project.learning;

import java.util.*;

public class Testing7 {

    public static void main(String[] args) {


        List<String> fruits = Arrays.asList("apple", null, "orange", "banana", null);
        // descending order with starting letter uppercase and null at last.


        List<String> list = fruits.stream()
                .map(e -> e == null ? null :
                        Character.toUpperCase(e.charAt(0)) + e.substring(1))
                .sorted(Comparator.nullsLast(String::compareTo))
                .toList();

//
//        List<String> list = fruits.stream()
//                .map(e -> e == null ? null :
//                        Character.toUpperCase(e.charAt(0)) + e.substring(1))
//                .sorted(Comparator.nullsLast(String::compareTo))
//                .toList();

//        List<String> list = fruits.stream()
//                .map(e -> e == null ? null :
//                        Character.toUpperCase(e.charAt(0)) + e.substring(1))
//                .sorted(Comparator.nullsLast(String::compareTo))
//                .toList();

        List<String> list1 = fruits.stream()
                .map(e -> e == null ? null :
                        Character.toUpperCase(e.charAt(0)) + e.substring(1))
                .sorted(Comparator.nullsLast(String::compareTo))
                .toList();

        System.out.println(list);


        System.out.println(extracted());

    }

    private static int extracted() {
        String s = "leetcode";


        System.out.println(s.length());
        Map<Character, Integer> map = new HashMap<>();

        for (Character c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c , 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;
    }

}
