package com.study.project.api.serviceImpl;

import com.study.project.api.dto.StudentDTO;
import com.study.project.api.entity.Students;
import com.study.project.api.repository.StudentsRepo;
import com.study.project.api.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentsRepo studentsRepo;

    @Override
    public List<StudentDTO> findAllStudents() {
        List<StudentDTO> studentDTOS = new ArrayList<>();
        List<Students> all = studentsRepo.findAll();
        all.stream()
                .forEach(e -> {
                    StudentDTO studentDTO = new StudentDTO();
                    studentDTO.setId(e.getId());
                    studentDTO.setAddress(e.getAddress());
                    studentDTO.setDepartment(e.getDepartment());
                    studentDTO.setName(e.getName());
                    studentDTOS.add(studentDTO);
                });
        return studentDTOS;
    }

    @Override
    public List<StudentDTO> addAllStudents(List<StudentDTO> studentDTOS) {
        List<Students> studentsList = new ArrayList<>();
        List<StudentDTO> studentDTOList = new ArrayList<>();
        studentDTOS.stream()
                .forEach(e -> {
                    Students students = new Students();
                    students.setName(e.getName());
                    students.setAddress(e.getAddress());
                    students.setDepartment(e.getDepartment());
                    studentsList.add(students);
                });
        List<Students> students = studentsRepo.saveAll(studentsList);
        students.stream()
                .forEach(e -> {
                    StudentDTO studentDTO = new StudentDTO();
                    studentDTO.setId(e.getId());
                    studentDTO.setAddress(e.getAddress());
                    studentDTO.setDepartment(e.getDepartment());
                    studentDTO.setName(e.getName());
                    studentDTOList.add(studentDTO);
                });
        return studentDTOList;
    }
}
