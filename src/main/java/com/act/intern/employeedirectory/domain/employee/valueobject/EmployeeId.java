package com.act.intern.employeedirectory.domain.employee.valueobject;

import com.act.intern.employeedirectory.shared.domain.ValueObject;

import java.util.Objects;

/**
 * Value Object representing an Employee's unique identifier.
 */
public final class EmployeeId implements ValueObject {
    
    private final Long value;
    
    private EmployeeId(Long value) {
        if (value == null || value <= 0) {
            throw new IllegalArgumentException("Employee ID must be a positive number");
        }
        this.value = value;
    }
    
    public static EmployeeId of(Long value) {
        return new EmployeeId(value);
    }
    
    public Long getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeId that = (EmployeeId) o;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return "EmployeeId{" + value + '}';
    }
}
