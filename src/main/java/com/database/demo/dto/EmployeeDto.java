package com.database.demo.dto;

import lombok.Data;

@Data
public class EmployeeDto {
    private Long id;
    private String name;
    private String position;
    private Double salary;
    private Long departmentId;
}