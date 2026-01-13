package com.study.project.interview;


import lombok.AllArgsConstructor;
import lombok.Data;


public class EmployeeResponse {

    private String name;

    private String address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public EmployeeResponse(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
