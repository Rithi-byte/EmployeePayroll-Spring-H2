package com.bridgelabz.employeepayrollapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
Add Validation to Name Field so the REST call can be validated
- To begin with make it a required field i.e. a not empty field
- Then add pattern to it
- The Validation needs to be done for both Create and Update REST Calls
*/
@Data                   // Lombok makes getters, setters, toString, equals and hashCode
@NoArgsConstructor      // needed to convert JSON into this object
@AllArgsConstructor
public class EmployeePayrollDTO {

    @NotEmpty(message = "Name is required")
    @Pattern(regexp = "^[A-Z][a-zA-Z\\s]{2,}$", message = "Name must start with a capital letter and have at least 3 letters")
    private String name;

    @NotNull(message = "Salary is required")
    @Min(value = 500, message = "Salary must be at least 500")
    private Long salary;
}
