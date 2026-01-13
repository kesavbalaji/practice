package com.study.project.learning;

public class Testing2 {


    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 6, 7, 8};
        int k = 4;

        int length = arr.length;

        if (k > length) {
            System.out.println("Invalid");
        }

        int window = 0;

        for (int i = 0; i < k; i++) {
            window = window + arr[i];
        }

        double maxAvg = (double)window / k;

        for (int i = k; i < length; i++) {
            window = window + arr[i] - arr[ i - k];
            double avg = (double) window / k;
            maxAvg = Math.max(maxAvg, avg);
        }
        System.out.println("Maximum Average = " + maxAvg);
    }
}
