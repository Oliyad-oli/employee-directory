package com.act.intern.employeedirectory.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class EmployeeResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private BigDecimal salary;

    private LocalDate hireDate;

    private DepartmentResponse department;
}