package com.study.project.interview;

import java.util.*;

public class DailyTemperatures {

    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] answer = new int[n];
        Stack<Integer> stack = new Stack<>(); // stores indices

        for (int currentIndex = 0; currentIndex < n; currentIndex++) {
            while (!stack.isEmpty() && temperatures[currentIndex] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                answer[prevIndex] = currentIndex - prevIndex;
            }
            stack.push(currentIndex);
        }
        return answer;
    }

    public static void main(String[] args) {
        int[] temp = {73,74,75,71,69,72,76,73};
        System.out.println(Arrays.toString(dailyTemperatures(temp)));
    }
}

