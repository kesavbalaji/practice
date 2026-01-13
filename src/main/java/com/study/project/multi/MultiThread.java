package com.study.project.multi;

public class MultiThread implements Runnable{


    @Override
    public void run() {
        System.out.println("Hello from run method..." + Thread.currentThread().getName());
    }

}
