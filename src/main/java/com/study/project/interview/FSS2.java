package com.study.project.interview;

import java.util.Arrays;

public class FSS2 {


    public static void main(String[] args) {

        int[] array = {1,2,1,3,4};

        int[] array1 = Arrays.stream(array)
                .distinct()
                .toArray();

        boolean equals = Arrays.equals(array1, array);

        if (Boolean.FALSE.equals(equals)) {
            System.out.println("Having duplicate..");
        } else {
            System.out.println("No duplicate array...");
        }

    }
}
