package com.study.project.multi;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MainMulti {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

//        Runnable runnable = new MultiThread();
//
//        Thread thread = new Thread(runnable);
//
//        thread.start();


        ExecutorService executorService = Executors.newFixedThreadPool(5);

        Runnable task = () -> {
            System.out.println("Process thread" + Thread.currentThread().getName());
        };

        executorService.submit(() -> {
            System.out.println("process" + Thread.currentThread().getName()); // () is runnable
        });


        Future<Integer> submit = executorService.submit(() -> 10 + 12);
        System.out.println(submit.get());

        executorService.submit(task);

        executorService.shutdown();

    }
}
