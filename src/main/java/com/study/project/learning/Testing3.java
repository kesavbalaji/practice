package com.study.project.learning;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Testing3 {

    public static void main(String[] args) {
        List<EmployeeDTO> list = Arrays.asList(
                    new EmployeeDTO("Alice", "25", "25000"),
                new EmployeeDTO("Bob", "35", "35000"),
                new EmployeeDTO("Charles", "50", "50000"));

        EmployeeDTO employeeDTO = list.stream()
                .sorted(Comparator.comparing(EmployeeDTO::getSalary).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(employeeDTO.getName() + "-" + employeeDTO.getSalary());

        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);

        List<Integer> list1 = numbers.stream()
                .collect(groupingBy(e -> e, counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();

        Map<Integer, Long> collect = numbers.stream()
                .collect(groupingBy(e -> e, counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));

        System.out.println(list1);

    }




}
