package com.act.intern.employeedirectory.service;

import com.act.intern.employeedirectory.domain.Department;
import com.act.intern.employeedirectory.domain.Employee;
import com.act.intern.employeedirectory.dto.DepartmentResponse;
import com.act.intern.employeedirectory.dto.EmployeeRequest;
import com.act.intern.employeedirectory.dto.EmployeeResponse;
import com.act.intern.employeedirectory.exception.DuplicateResourceException;
import com.act.intern.employeedirectory.exception.ResourceNotFoundException;
import com.act.intern.employeedirectory.repository.DepartmentRepository;
import com.act.intern.employeedirectory.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public List<EmployeeResponse> getAllEmployees(
            Long departmentId,
            int page,
            int size,
            String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        Page<Employee> employees;

        if (departmentId != null) {

            employees = employeeRepository.findByDepartmentId(
                    departmentId,
                    pageable);

        } else {

            employees = employeeRepository.findAll(pageable);
        }

        return employees.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<EmployeeResponse> searchEmployees(
            String keyword,
            int page,
            int size,
            String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        Page<Employee> employees =
                employeeRepository
                        .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                                keyword,
                                keyword,
                                pageable);

        return employees.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<EmployeeResponse> getEmployeesBySalaryRange(
            BigDecimal minSalary,
            BigDecimal maxSalary,
            int page,
            int size,
            String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        Page<Employee> employees =
                employeeRepository.findBySalaryBetween(
                        minSalary,
                        maxSalary,
                        pageable);

        return employees.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public EmployeeResponse getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));

        return mapToResponse(employee);
    }

    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {

        if (employeeRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "Employee email already exists");
        }

        Department department = departmentRepository.findById(
                        request.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with id: "
                                        + request.getDepartmentId()));

        Employee employee = Employee.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .salary(request.getSalary())
                .hireDate(request.getHireDate())
                .department(department)
                .build();

        Employee savedEmployee =
                employeeRepository.save(employee);

        return mapToResponse(savedEmployee);
    }

    @Transactional
    public EmployeeResponse updateEmployee(
            Long id,
            EmployeeRequest request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));

        if (!employee.getEmail().equals(request.getEmail())
                && employeeRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "Employee email already exists");
        }

        Department department = departmentRepository.findById(
                        request.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with id: "
                                        + request.getDepartmentId()));

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setSalary(request.getSalary());
        employee.setHireDate(request.getHireDate());
        employee.setDepartment(department);

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    @Transactional
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));

        employeeRepository.delete(employee);
    }

    private EmployeeResponse mapToResponse(Employee employee) {

        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .hireDate(employee.getHireDate())
                .department(
                        DepartmentResponse.builder()
                                .id(employee.getDepartment().getId())
                                .name(employee.getDepartment().getName())
                                .description(employee.getDepartment().getDescription())
                                .build()
                )
                .build();
    }
}