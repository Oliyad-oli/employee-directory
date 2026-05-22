package com.act.intern.employeedirectory.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DepartmentResponse {

    private Long id;
    private String name;
    private String description;
}