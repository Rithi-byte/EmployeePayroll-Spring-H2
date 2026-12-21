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
Provide User Friendly Error Response in case validation fails
- Create a Custom Exception Handlers class and use @ControllerAdvice Annotation
- To handle Validation Errors create @ExceptionHandler method for MethodArgumentNotValidException class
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
}
