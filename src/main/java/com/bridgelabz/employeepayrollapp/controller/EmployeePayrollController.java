package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import com.bridgelabz.employeepayrollapp.service.IEmployeePayrollService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
Use Lombok Library for Logging
- Using Annotation @Slf4j at Class Level, Logging is activated
- Logging Levels, Files and Patterns are handled in application.properties
*/
@Slf4j                           // Lombok adds: private static final Logger log
@RestController                  // return values are converted to JSON
@RequestMapping("/employeepayrollservice")        // common start of every URL here
@CrossOrigin                     // lets the Employee Payroll UI call from another port
public class EmployeePayrollController {

    @Autowired      // Spring injects the service object here
    private IEmployeePayrollService service;

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        log.info("GET all");
        return new ResponseEntity<>(new ResponseDTO("Get call success", service.getAll()), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable long id) {
        log.info("GET id {}", id);
        return new ResponseEntity<>(new ResponseDTO("Get call success for id: " + id, service.getById(id)), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody EmployeePayrollDTO dto) {
        log.info("POST create {}", dto);
        return new ResponseEntity<>(new ResponseDTO("Created data successfully", service.create(dto)), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable long id, @Valid @RequestBody EmployeePayrollDTO dto) {
        log.info("PUT update id {} with {}", id, dto);
        return new ResponseEntity<>(new ResponseDTO("Updated data successfully for id: " + id, service.update(id, dto)), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable long id) {
        log.info("DELETE id {}", id);
        service.delete(id);
        return new ResponseEntity<>(new ResponseDTO("Deleted data successfully for id: " + id, null), HttpStatus.OK);
    }
}
