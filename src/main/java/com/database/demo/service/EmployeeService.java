package com.database.demo.service;

import com.database.demo.dto.EmployeeDto;
import com.database.demo.model.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> allEmployees();
    Employee createEmployee(EmployeeDto employeeDto);
    Employee updateEmployee(Long id, EmployeeDto employeeDto);
    Employee getDetail(Long id);
    void delete(Long id);
}