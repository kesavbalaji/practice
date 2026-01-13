package com.study.project.api.service;


import com.study.project.api.dto.StudentDTO;

import java.util.List;

public interface StudentService {

    public List<StudentDTO> findAllStudents();

    List<StudentDTO> addAllStudents(List<StudentDTO> studentDTOS);
}
