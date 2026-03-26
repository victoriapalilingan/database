package com.database.demo.controller;

import com.database.demo.dto.StudentDto;
import com.database.demo.model.Student;
import com.database.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<Student> getStudents() {
        return studentService.allStudents();
    }

    @PostMapping
    public Student createStudent(@RequestBody StudentDto studentDto) {
        return studentService.createStudent(studentDto);
    }

    @PutMapping("/{id}")
    public Student updateData(@PathVariable("id") Long id, @RequestBody StudentDto studentDto) {
        return studentService.updateStudent(id, studentDto);
    }

    @DeleteMapping("/{id}")
    public void deleteDate(@PathVariable("id") Long id) {
        studentService.delete(id);
    }
}