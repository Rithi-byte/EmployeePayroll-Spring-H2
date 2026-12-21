package com.bridgelabz.employeepayrollapp.model;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import lombok.Getter;
import lombok.ToString;

// Model: the data the app keeps, with an id
@Getter       // Lombok makes the getters
@ToString     // Lombok makes toString, used in the logs
public class EmployeePayrollData {
    private long id;
    private String name;
    private long salary;

    public EmployeePayrollData(long id, EmployeePayrollDTO dto) {
        this.id = id;
        updateData(dto);
    }

    // Copies the new values from the DTO
    public void updateData(EmployeePayrollDTO dto) {
        this.name = dto.getName();
        this.salary = dto.getSalary();
    }
}
