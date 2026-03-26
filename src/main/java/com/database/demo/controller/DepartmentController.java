package com.database.demo.controller;

import com.database.demo.dto.DepartmentDto;
import com.database.demo.model.Department;
import com.database.demo.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public List<Department> getDepartments() {
        return departmentService.allDepartments();
    }

    @PostMapping
    public Department createDepartment(@RequestBody DepartmentDto departmentDto) {
        return departmentService.createDepartment(departmentDto);
    }

    @PutMapping("/{id}")
    public Department updateData(@PathVariable("id") Long id, @RequestBody DepartmentDto departmentDto) {
        return departmentService.updateDepartment(id, departmentDto);
    }

    @GetMapping("/{id}")
    public Department getDetail(@PathVariable("id") Long id) {
        return departmentService.getDetail(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDate(@PathVariable("id") Long id) {
        departmentService.delete(id);
    }
}