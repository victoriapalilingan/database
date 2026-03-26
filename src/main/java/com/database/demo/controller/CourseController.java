package com.database.demo.controller;

import com.database.demo.dto.CourseDto;
import com.database.demo.model.Course;
import com.database.demo.service.CouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CouseService couseService;

    @GetMapping
    public List<Course> getCourses() {
        return couseService.allCourses();
    }

    @PostMapping
    public Course createCourse(@RequestBody CourseDto courseDto) {
        return couseService.createCourse(courseDto);
    }

    @PutMapping("/{id}")
    public Course updateData(@PathVariable("id") Long id, @RequestBody CourseDto courseDto) {
        return couseService.updateCourse(id, courseDto);
    }

    @DeleteMapping("/{id}")
    public void deleteDate(@PathVariable("id") Long id) {
        couseService.delete(id);
    }
}