package com.database.demo.service;

import com.database.demo.dto.DepartmentDto;
import com.database.demo.model.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> allDepartments();
    Department createDepartment(DepartmentDto departmentDto);
    Department updateDepartment(Long id, DepartmentDto departmentDto);
    Department getDetail(Long id);
    void delete(Long id);
}