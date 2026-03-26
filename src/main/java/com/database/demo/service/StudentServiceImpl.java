package com.database.demo.service;

import com.database.demo.dto.StudentDto;
import com.database.demo.model.Course;
import com.database.demo.model.Student;
import com.database.demo.repository.CourseRepository;
import com.database.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Override
    public List<Student> allStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student createStudent(StudentDto studentDto) {
        Student student = new Student();
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());

        if (studentDto.getCourseIds() != null) {
            List<Course> courses = courseRepository.findAllById(studentDto.getCourseIds());
            student.setCourses(courses);
        }

        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(Long id, StudentDto studentDto) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            student.get().setName(studentDto.getName());
            student.get().setEmail(studentDto.getEmail());

            if (studentDto.getCourseIds() != null) {
                List<Course> courses = courseRepository.findAllById(studentDto.getCourseIds());
                student.get().setCourses(courses);
            }

            studentRepository.save(student.get());
        }
        return student.get();
    }

    @Override
    public Student getDetail(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.get();
    }

    @Override
    public void delete(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        studentRepository.existsById(id);
        studentRepository.delete(student.get());
    }
}