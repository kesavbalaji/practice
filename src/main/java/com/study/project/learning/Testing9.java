package com.study.project.learning;

import java.security.SecureRandom;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Testing9 {

    public static void main(String[] args) {

        // contains in another list

        List<Integer> list1 = Arrays.asList(1, 2, 4, 5, 6, 7);

        List<Integer> list = Arrays.asList(1, 2, 0, 0, 9);

        List<Integer> list2 = list.stream()
                .filter(list1::contains)
                .toList();

        System.out.println(list2);

        /////////////////////////////////////////////////////////////////////////////////////////////////////////

        // Duplicate count

        List<String> list3 = Arrays.asList("Alice", "John", "Alice", "Martha", "Jonas", "John", "Alice");

        Map<String, Long> collect = list3.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(collect);

        /////////////////////////////////////////////////////////////////////////////////////////////////////////

        // Move zeros to the end

        int[] nums = {0, 1, 4, 0, 0, 3, 12};

        int j = 0; // index for non-zero elements

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j] = nums[i];
                j++;
            }
        }

        // fill remaining positions with zero
        while (j < nums.length) {
            nums[j] = 0;
            j++;
        }

        System.out.println(Arrays.toString(nums));

        /////////////////////////////////////////////////////////////////////////////////////////////////////////

        // Find the missing Number

        int[] arr = {1, 3, 5, 8, 9};

        int min = Arrays.stream(arr).min().getAsInt();

        int max = Arrays.stream(arr).max().getAsInt();

        Set<Integer> collect1 = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toSet());

        List<Integer> list4 = IntStream.rangeClosed(min, max)
                .boxed()
                .filter(x -> !collect1.contains(x))
                .toList();

        System.out.println(list4);


        /////////////////////////////////////////////////////////////////////////////////////////////////////////

        //Reverse a integer like 4500 into 0054 is not possible in integer so

        int value = 4500;

        String s = String.valueOf(value);

        String string = new StringBuilder(s).reverse().toString();

        System.out.println(string);

        // if we have 1234 it is possible using integer and not string builder is needed

        int value1 = 1234;

        int reverse = 0;

        while (value1 != 0) {
            int digit = value1 % 10;
            reverse = reverse * 10 + digit;
            value1 = value1 / 10;
        }

        System.out.println(reverse);

        ///////////////////////////////////////////////////////////////////////////////////////////////////////////////

        // Reverse a word.

        String string1 = "Hi hello how are you";

        String[] word = string1.split(" ");

        StringBuilder stringBuilder = new StringBuilder();

        for (int i = word.length - 1; i >= 0; i--) {
            stringBuilder.append(word[i]);
            if (i != 0) {
                stringBuilder.append(" ");
            }
        }

        System.out.println(stringBuilder.toString());

        // using streams

        String collect2 = Arrays.stream(string1.split(" "))
                .map(words -> new StringBuilder(words).reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println(collect2);


        List<String> list5 = Arrays.asList(string1.split(" "));
        Collections.reverse(list5);

        System.out.println(String.join(" ", list5));

        ///////////////////////////////////////////////

        // Reverse a word also

        String string2 = "Hi hello how are you";

        String[] split = string2.split(" ");

        StringBuilder stringBuilder1 = new StringBuilder();

        for (int i = split.length - 1; i >= 0; i--) {
            stringBuilder1.append(new StringBuilder(split[i]).reverse());
            if (i != 0) {
                stringBuilder1.append(" ");
            }
        }
        System.out.println(stringBuilder1);

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //OTP

        int length = 6;

        SecureRandom secureRandom = new SecureRandom();

        String otp = secureRandom.ints(length, 0, 10)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(otp);

        ////////////////////////////////////////////////////////////////////////////////////////////////////////////

        // print only particular value in an array

        int[] arr2 = {2, 3, 3, 2};
        int value2 = 3;


        int extracted = extracted(arr2, value2, arr);

        for (int i = 0; i < extracted; i++) {
            System.out.println(arr2[i] + " ");

        }

        System.out.println(Arrays.toString(arr2));
    }

    private static int extracted(int[] arr2, int value2, int[] arr) {
        int p = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] != value2) {
                arr[p] = arr[i];
                p++;
            }
        }
        return p;
    }

}
