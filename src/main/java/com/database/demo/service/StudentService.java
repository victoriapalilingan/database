package com.database.demo.service;

import com.database.demo.dto.StudentDto;
import com.database.demo.model.Student;

import java.util.List;

public interface StudentService {
    List<Student> allStudents();
    Student createStudent(StudentDto studentDto);
    Student updateStudent(Long id, StudentDto studentDto);
    Student getDetail(Long id);
    void delete(Long id);
}