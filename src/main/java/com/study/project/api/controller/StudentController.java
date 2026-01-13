package com.study.project.api.controller;


import com.study.project.api.dto.StudentDTO;
import com.study.project.api.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService studentService;


    CompletableFuture<List<StudentDTO>> getStudents() {
        return  CompletableFuture
                .supplyAsync(() -> studentService.findAllStudents());
    }

    @GetMapping("/getStudents")
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        try {
            List<StudentDTO> allStudents = studentService.findAllStudents();
            return new ResponseEntity<>(allStudents, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/addStudents")
    public ResponseEntity<List<StudentDTO>> addStudent(@RequestBody List<StudentDTO> studentDTO) {
        try {
            List<StudentDTO> studentDTOS = studentService.addAllStudents(studentDTO);
            return new ResponseEntity<>(studentDTOS, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/getStudentsCompletableFuture")
    public CompletableFuture<List<StudentDTO>> getStudentsByCompletableFuture() {
        try {
           return getStudents();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
