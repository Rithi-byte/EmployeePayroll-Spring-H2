package com.bridgelabz.employeepayrollapp.exception;

import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/*
Ability to throw User Friendly Errors in case Employee Id is not found in Employee Payroll App
- Define a Custom Exception and throw it when the Id is passed as parameter
- Handle such Exceptions in @ExceptionHandler method for EmployeePayrollException class
*/
@Slf4j
@ControllerAdvice      // Spring calls this class when a REST call throws an exception
public class EmployeePayrollExceptionHandler {

    private static final String MESSAGE = "Exception while processing REST Request";

    // @Valid failed: send back every broken rule as a list
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO> handleValidation(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .sorted()
                .toList();
        log.warn("Invalid data: {}", errors);
        return new ResponseEntity<>(new ResponseDTO(MESSAGE, errors), HttpStatus.BAD_REQUEST);
    }

    // Employee id not found
    @ExceptionHandler(EmployeePayrollException.class)
    public ResponseEntity<ResponseDTO> handleNotFound(EmployeePayrollException exception) {
        log.warn(exception.getMessage());
        return new ResponseEntity<>(new ResponseDTO(MESSAGE, exception.getMessage()), HttpStatus.NOT_FOUND);
    }
}
