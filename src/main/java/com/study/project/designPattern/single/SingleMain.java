package com.study.project.designPattern.single;

public class SingleMain {

    public static void main(String[] args) {
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();

        System.out.println(c1.getEnvironment());
        System.out.println(c1 == c2); // true
    }
}
