package com.study.project.interview;


import java.util.UUID;

@FunctionalInterface
public interface TestingFunctional {


    void getNameById(UUID id);

    static void getNameByName(UUID id) {
        
    }
}
