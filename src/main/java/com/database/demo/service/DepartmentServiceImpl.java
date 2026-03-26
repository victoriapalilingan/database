package com.database.demo.service;

import com.database.demo.dto.DepartmentDto;
import com.database.demo.model.Department;
import com.database.demo.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public List<Department> allDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department createDepartment(DepartmentDto departmentDto) {
        Department department = new Department();
        department.setName(departmentDto.getName());
        department.setLocation(departmentDto.getLocation());
        return departmentRepository.save(department);
    }

    @Override
    public Department updateDepartment(Long id, DepartmentDto departmentDto) {
        Optional<Department> department = departmentRepository.findById(id);
        if (department.isPresent()) {
            department.get().setName(departmentDto.getName());
            department.get().setLocation(departmentDto.getLocation());
            departmentRepository.save(department.get());
        }
        return department.get();
    }

    @Override
    public Department getDetail(Long id) {
        Optional<Department> department = departmentRepository.findById(id);
        return department.get();
    }

    @Override
    public void delete(Long id) {
        Optional<Department> department = departmentRepository.findById(id);
        departmentRepository.existsById(id);
        departmentRepository.delete(department.get());
    }
}