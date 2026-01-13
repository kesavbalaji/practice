package com.study.project.interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.IntStream;

public class Altrimatrix {

    public static void main(String[] args) {


        int[] arr = {4,5,0,6,0,2,1};
        int p = 0;


        int[] array = IntStream.concat(Arrays.stream(arr).filter(n -> n != 0).sorted(),
                Arrays.stream(arr).filter(n -> n == 0)).toArray();

        System.out.println(Arrays.toString(array));

//        int[] array = Arrays.stream(arr).sorted().toArray();
//
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] != 0) {
//                array[p] = array[i];
//                p++;
//            }
//        }
//
//        while (p < array.length) {
//            array[p] = 0;
//            p++;
//        }
//
//        System.out.println(Arrays.toString(array));
    }
}
