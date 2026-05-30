package com.act.intern.employeedirectory.domain.employee.valueobject;

import com.act.intern.employeedirectory.shared.domain.ValueObject;
import com.act.intern.employeedirectory.shared.domain.exception.DomainException;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Value Object representing an Employee's salary.
 * Enforces business rules around salary values.
 */
public final class Salary implements ValueObject {
    
    private static final BigDecimal MIN_SALARY = BigDecimal.ZERO;
    private static final BigDecimal MAX_SALARY = new BigDecimal("99999999999999.99");
    
    private final BigDecimal value;
    
    private Salary(BigDecimal value) {
        if (value == null) {
            throw new InvalidSalaryException("Salary cannot be null");
        }
        
        if (value.compareTo(MIN_SALARY) <= 0) {
            throw new InvalidSalaryException("Salary must be greater than zero");
        }
        
        if (value.compareTo(MAX_SALARY) > 0) {
            throw new InvalidSalaryException("Salary exceeds maximum allowed value");
        }
        
        if (value.scale() > 2) {
            throw new InvalidSalaryException("Salary cannot have more than 2 decimal places");
        }
        
        this.value = value;
    }
    
    public static Salary of(BigDecimal value) {
        return new Salary(value);
    }
    
    public BigDecimal getValue() {
        return value;
    }
    
    /**
     * Check if this salary is within a given range.
     */
    public boolean isBetween(Salary min, Salary max) {
        return this.value.compareTo(min.value) >= 0 && 
               this.value.compareTo(max.value) <= 0;
    }
    
    /**
     * Increase salary by a percentage.
     */
    public Salary increaseByPercentage(BigDecimal percentage) {
        if (percentage.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidSalaryException("Percentage cannot be negative");
        }
        BigDecimal increase = value.multiply(percentage).divide(new BigDecimal("100"));
        return Salary.of(value.add(increase));
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Salary salary = (Salary) o;
        return Objects.equals(value, salary.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
    
    /**
     * Exception thrown when salary validation fails.
     */
    public static class InvalidSalaryException extends DomainException {
        public InvalidSalaryException(String message) {
            super(message, "INVALID_SALARY");
        }
    }
}
