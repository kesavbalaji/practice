package com.study.project.designPattern.single;

public class AppConfig {


    // Application configuration / Kafka config / DB config
    //Only one instance should exist.

    private static volatile AppConfig instance;

    private String environment;

    private AppConfig() {
        this.environment = "PROD";
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    public String getEnvironment() {
        return environment;
    }
}
