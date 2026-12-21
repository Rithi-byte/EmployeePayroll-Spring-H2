package com.bridgelabz.employeepayrollapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
Use Lombok Library to auto generate getters and setters for the DTO
- Add Lombok Dependency to POM File
*/
@Data                   // Lombok makes getters, setters, toString, equals and hashCode
@NoArgsConstructor      // needed to convert JSON into this object
@AllArgsConstructor
public class EmployeePayrollDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be more than 0")
    private Long salary;
}
