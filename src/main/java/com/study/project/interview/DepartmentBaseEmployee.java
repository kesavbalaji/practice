package com.study.project.interview;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

public class DepartmentBaseEmployee {

    private String department;

    private List<EmployeeResponse> employees;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<EmployeeResponse> getEmployees() {
        return employees;
    }

    public void setEmployees(List<EmployeeResponse> employees) {
        this.employees = employees;
    }

    public DepartmentBaseEmployee(String department, List<EmployeeResponse> employees) {
        this.department = department;
        this.employees = employees;
    }
}
