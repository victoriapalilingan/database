package com.database.demo.service;

import com.database.demo.dto.EmployeeDto;
import com.database.demo.model.Department;
import com.database.demo.model.Employee;
import com.database.demo.repository.DepartmentRepository;
import com.database.demo.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public List<Employee> allEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee createEmployee(EmployeeDto employeeDto) {
        Employee employee = new Employee();
        employee.setName(employeeDto.getName());
        employee.setPosition(employeeDto.getPosition());
        employee.setSalary(employeeDto.getSalary());

        Optional<Department> department = departmentRepository.findById(employeeDto.getDepartmentId());
        if (department.isPresent()) {
            employee.setDepartment(department.get());
        }

        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeDto employeeDto) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if (employee.isPresent()) {
            employee.get().setName(employeeDto.getName());
            employee.get().setPosition(employeeDto.getPosition());
            employee.get().setSalary(employeeDto.getSalary());

            Optional<Department> department = departmentRepository.findById(employeeDto.getDepartmentId());
            if (department.isPresent()) {
                employee.get().setDepartment(department.get());
            }

            employeeRepository.save(employee.get());
        }
        return employee.get();
    }

    @Override
    public Employee getDetail(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        return employee.get();
    }

    @Override
    public void delete(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        employeeRepository.existsById(id);
        employeeRepository.delete(employee.get());
    }
}