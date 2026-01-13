package com.study.project.learning;

import java.util.PriorityQueue;

public class Testing11 {

    public static void main(String[] args) {

        //find the kth largest number in array

        int[] nums = {3,2,1,5,6,4};

        int k = 4;

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        for (int n : nums) {
            priorityQueue.offer(n);
            if (priorityQueue.size() > k) {
                priorityQueue.poll();
            }
            System.out.println(priorityQueue.peek());
        }

    }
}
