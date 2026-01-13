package com.study.project.learning;

import java.util.HashSet;
import java.util.Set;

public class Learning {

//    public static void main(String[] args) {
//
//        String value = "pwwkew";
//
//
//
//        int count = 0;
//        char[] charArray = value.toCharArray();
//        Set<Character> map = new HashSet<>();
//        for (char c : charArray) {
//            if (map.contains(c)) {
//                map.remove(c);
//                map.add(c);
//                count = map.size();
//            } else {
//                map.add(c);
//            }
//        }
//        System.out.println(count);
//    }

    public static void main(String[] args) {

        //Given a string, find the length of the longest substring without repeating characters.

        String value = "abcabcbb";
        char[] chars = value.toCharArray();

        int left = 0;
        int max = 0;

        Set<Character> set = new HashSet<>();

        for (int right = 0; right < chars.length; right++) {

            char c = chars[right];

            while (set.contains(c)) {
                set.remove(chars[left]);
                left++;
            }

            set.add(c);
            max = Math.max(max, set.size());
        }

        System.out.println(max);
    }

}
