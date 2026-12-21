package com.bridgelabz.employeepayrollapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
Create a Employee Payroll Spring Project to cater to REST Request from Employee Payroll UI
*/
@SpringBootApplication      // scans com.bridgelabz.employeepayrollapp and its sub-packages
public class EmployeePayrollAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployeePayrollAppApplication.class, args);   // starts Tomcat on port 8080
    }
}
