package com.study.project.api.dto;

import java.util.UUID;

public class StudentDTO {

    private Long id;

    private String name;

    private String address;

    private String department;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public StudentDTO(Long id, String name, String address, String department) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.department = department;
    }

    public StudentDTO() {}
}
