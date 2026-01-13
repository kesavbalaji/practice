package com.study.project.learning;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class Testing5 {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("John", "HR", 50000),
                new Employee("Alice", "IT", 60000),
                new Employee("Bob", "HR", 55000),
                new Employee("Jane", "IT", 62000),
                new Employee("Eva", "Finance", 70000),
                new Employee("Michael", "Finance", 75000)
        );


        List<String> list = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment))
                .entrySet().stream()
                .map(e -> {
                    Optional<Employee> first = e.getValue().stream()
                            .sorted(Comparator.comparingInt(Employee::getSalary).reversed())
                            .skip(1)
                            .findFirst();

                    return e.getKey() + "->" + first.get().getName() + "->" + first.get().getSalary();

                }).toList();

        System.out.println(list);


        CompletableFuture.supplyAsync(() -> "Kesav")
                .thenApply(name -> name.toUpperCase())
                .thenAccept(result -> System.out.println(result));

    }
}
