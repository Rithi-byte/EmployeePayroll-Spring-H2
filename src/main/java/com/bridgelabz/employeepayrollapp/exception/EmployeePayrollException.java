package com.bridgelabz.employeepayrollapp.exception;

// Thrown when no Employee has the given id; handled in EmployeePayrollExceptionHandler
public class EmployeePayrollException extends RuntimeException {
    public EmployeePayrollException(String message) {
        super(message);
    }
}
