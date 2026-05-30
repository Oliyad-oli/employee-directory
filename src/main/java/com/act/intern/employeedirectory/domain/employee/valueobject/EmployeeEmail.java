package com.act.intern.employeedirectory.domain.employee.valueobject;

import com.act.intern.employeedirectory.shared.domain.ValueObject;
import com.act.intern.employeedirectory.shared.domain.exception.DomainException;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value Object representing an Employee's email address.
 * Validates email format and enforces business rules.
 */
public final class EmployeeEmail implements ValueObject {
    
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );
    
    private final String value;
    
    private EmployeeEmail(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidEmailException("Email cannot be null or blank");
        }
        
        String trimmedEmail = value.trim().toLowerCase();
        
        if (!EMAIL_PATTERN.matcher(trimmedEmail).matches()) {
            throw new InvalidEmailException("Invalid email format: " + value);
        }
        
        if (trimmedEmail.length() > 150) {
            throw new InvalidEmailException("Email cannot exceed 150 characters");
        }
        
        this.value = trimmedEmail;
    }
    
    public static EmployeeEmail of(String value) {
        return new EmployeeEmail(value);
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EmployeeEmail that = (EmployeeEmail) o;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value;
    }
    
    /**
     * Exception thrown when email validation fails.
     */
    public static class InvalidEmailException extends DomainException {
        public InvalidEmailException(String message) {
            super(message, "INVALID_EMAIL");
        }
    }
}
