package com.study.project.learning;


import java.util.Arrays;

public class testing6 {


    public static void main(String[] args) {

        String a = "cat";
        String b = "tac";

        char[] charArray = a.toCharArray();
        char[] charArray1 = b.toCharArray();

        Arrays.sort(charArray);
        Arrays.sort(charArray1);

        if (Arrays.equals(charArray1, charArray)) {
            System.out.println("Valid Anagram");
        } else {
            System.out.println("Not a valid");
        }

//        int count = 0;
//        for (int i = 0; i < a.length(); i++) {
//            for (int j = 0; j < b.length(); j++) {
//                if (a.charAt(i) == b.charAt(j)){
//                    count += 1;
//                }
//            }
//        }
//        if (count == a.length()) {
//            System.out.println("It's a valid anagram");
//        } else {
//            System.out.println("Not a valid");
//        }


        String s = "hello";

        char[] charArray2 = s.toCharArray();

        try {

        } finally {

        }
    }


}
