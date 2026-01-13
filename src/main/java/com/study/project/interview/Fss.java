package com.study.project.interview;

import java.util.Map;
import java.util.stream.Collectors;

public class Fss {

    public static void main(String[] args) {
        String string = "samsung";

        Map<Character, Long> collect = string.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

        System.out.println(collect);


        int value = 835621;
        StringBuilder stringBuilder = new StringBuilder();
        String stringNumber = String.valueOf(value);

        stringNumber.chars()
                .forEach(c -> {
                    int digit = Character.getNumericValue(c);

                    if (digit % 2 == 0) {
                        stringBuilder.append('e');
                    } else {
                        stringBuilder.append((char) c);
                    }
                });

        System.out.println(stringBuilder);
    }

}
