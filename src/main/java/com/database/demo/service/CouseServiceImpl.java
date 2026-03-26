package com.database.demo.service;

import com.database.demo.dto.CourseDto;
import com.database.demo.model.Course;
import com.database.demo.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CouseServiceImpl implements CouseService {

    private final CourseRepository courseRepository;

    @Override
    public List<Course> allCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course createCourse(CourseDto courseDto) {
        Course course = new Course();
        course.setTitle(courseDto.getTitle());
        course.setCode(courseDto.getCode());
        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Long id, CourseDto courseDto) {
        Optional<Course> course = courseRepository.findById(id);
        if (course.isPresent()) {
            course.get().setTitle(courseDto.getTitle());
            course.get().setCode(courseDto.getCode());
            courseRepository.save(course.get());
        }
        return course.get();
    }

    @Override
    public Course getDetail(Long id) {
        Optional<Course> course = courseRepository.findById(id);
        return course.get();
    }

    @Override
    public void delete(Long id) {
        Optional<Course> course = courseRepository.findById(id);
        courseRepository.existsById(id);
        courseRepository.delete(course.get());
    }
}