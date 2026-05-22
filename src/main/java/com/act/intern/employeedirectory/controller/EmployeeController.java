package com.act.intern.employeedirectory.controller;

import com.act.intern.employeedirectory.dto.EmployeeRequest;
import com.act.intern.employeedirectory.dto.EmployeeResponse;
import com.act.intern.employeedirectory.service.EmployeeService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public List<EmployeeResponse> getAllEmployees(

            @RequestParam(required = false)
            Long departmentId,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy) {

        return employeeService.getAllEmployees(
                departmentId,
                page,
                size,
                sortBy);
    }

    @GetMapping("/search")
    public List<EmployeeResponse> searchEmployees(

            @RequestParam String keyword,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy) {

        return employeeService.searchEmployees(
                keyword,
                page,
                size,
                sortBy);
    }

    @GetMapping("/filter")
    public List<EmployeeResponse> getEmployeesBySalaryRange(

            @RequestParam BigDecimal minSalary,

            @RequestParam BigDecimal maxSalary,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "salary")
            String sortBy) {

        return employeeService.getEmployeesBySalaryRange(
                minSalary,
                maxSalary,
                page,
                size,
                sortBy);
    }

    @GetMapping("/{id}")
    public EmployeeResponse getEmployeeById(
            @PathVariable Long id) {

        return employeeService.getEmployeeById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(
            @Valid @RequestBody EmployeeRequest request) {

        return employeeService.createEmployee(request);
    }

    @PutMapping("/{id}")
    public EmployeeResponse updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {

        return employeeService.updateEmployee(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);
    }
}