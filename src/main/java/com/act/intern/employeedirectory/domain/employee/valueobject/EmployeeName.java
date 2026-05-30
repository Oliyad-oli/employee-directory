package com.act.intern.employeedirectory.domain.employee.valueobject;

import com.act.intern.employeedirectory.shared.domain.ValueObject;

import java.util.Objects;

/**
 * Value Object representing an Employee's full name.
 */
public final class EmployeeName implements ValueObject {
    
    private final String firstName;
    private final String lastName;
    
    private EmployeeName(String firstName, String lastName) {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name cannot be null or blank");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be null or blank");
        }
        
        if (firstName.length() > 100) {
            throw new IllegalArgumentException("First name cannot exceed 100 characters");
        }
        if (lastName.length() > 100) {
            throw new IllegalArgumentException("Last name cannot exceed 100 characters");
        }
        
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
    }
    
    public static EmployeeName of(String firstName, String lastName) {
        return new EmployeeName(firstName, lastName);
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeName that = (EmployeeName) o;
        return Objects.equals(firstName, that.firstName) && 
               Objects.equals(lastName, that.lastName);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName);
    }
    
    @Override
    public String toString() {
        return getFullName();
    }
}
