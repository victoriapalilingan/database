package com.database.demo.dto;

import lombok.Data;

import java.util.List;

@Data
public class StudentDto {
    private Long id;
    private String name;
    private String email;
    private List<Long> courseIds;
}