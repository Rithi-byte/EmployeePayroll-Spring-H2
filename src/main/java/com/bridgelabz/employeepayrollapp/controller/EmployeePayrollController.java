package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
Introducing DTO and Model to Employee Payroll App
- Keep the DTO and Model simple with only Name and Salary
- Test the REST Calls using CURL
*/
@RestController                  // return values are converted to JSON
@RequestMapping("/employeepayrollservice")        // common start of every URL here
@CrossOrigin                     // lets the Employee Payroll UI call from another port
public class EmployeePayrollController {

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        // The controller makes the Model itself for now
        return new ResponseEntity<>(new ResponseDTO("Get call success", List.of(new EmployeePayrollData(1, new EmployeePayrollDTO("Lisa", 2000L)))), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Get call success for id: " + id, new EmployeePayrollData(id, new EmployeePayrollDTO("Lisa", 2000L))), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody EmployeePayrollDTO dto) {
        return new ResponseEntity<>(new ResponseDTO("Created data successfully", new EmployeePayrollData(1, dto)), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable long id, @Valid @RequestBody EmployeePayrollDTO dto) {
        return new ResponseEntity<>(new ResponseDTO("Updated data successfully for id: " + id, new EmployeePayrollData(id, dto)), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Deleted data successfully for id: " + id, null), HttpStatus.OK);
    }
}
