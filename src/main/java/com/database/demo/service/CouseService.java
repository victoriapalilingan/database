package com.database.demo.service;

import com.database.demo.dto.CourseDto;
import com.database.demo.model.Course;

import java.util.List;

public interface CouseService {
    List<Course> allCourses();
    Course createCourse(CourseDto courseDto);
    Course updateCourse(Long id, CourseDto courseDto);
    Course getDetail(Long id);
    void delete(Long id);
}