package com.database.demo.controller;

import com.database.demo.dto.EmployeeDto;
import com.database.demo.model.Employee;
import com.database.demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public List<Employee> getEmployees() {
        return employeeService.allEmployees();
    }

    @PostMapping
    public Employee createEmployee(@RequestBody EmployeeDto employeeDto) {
        return employeeService.createEmployee(employeeDto);
    }

    @PutMapping("/{id}")
    public Employee updateData(@PathVariable("id") Long id, @RequestBody EmployeeDto employeeDto) {
        return employeeService.updateEmployee(id, employeeDto);
    }

    @GetMapping("/{id}")
    public Employee getDetail(@PathVariable("id") Long id) {
        return employeeService.getDetail(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDate(@PathVariable("id") Long id) {
        employeeService.delete(id);
    }
}