package com.study.project.interview;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.groupingBy;



public class MainClass {


    public static void main(String[] args) {


        List<Employee> employees = Arrays.asList(new Employee("kesav",  "chennai", "EEE"),
                new Employee("Jonas", "Madurai", "ECE"),
                new Employee("Khanwald", "Germany", "CIVIL"));


        List<DepartmentBaseEmployee> list = employees.stream()
                .collect(groupingBy(Employee::getDepartment))
                .entrySet()
                .stream()
                .map(entry -> new DepartmentBaseEmployee(
                        entry.getKey(),
                        entry.getValue()
                                .stream()
                                .map(e -> new EmployeeResponse(e.getName(), e.getAddress()))
                                .toList()
                )).toList();

        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(list));


    }
}
