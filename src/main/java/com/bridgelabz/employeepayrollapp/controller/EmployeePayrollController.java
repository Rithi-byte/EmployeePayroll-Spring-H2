package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import com.bridgelabz.employeepayrollapp.service.IEmployeePayrollService;
import jakarta.validation.Valid;
import java.util.List;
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
Introducing Services Layer in Employee Payroll App
- The Services Layer manages the Model, not the Controller
- Use Autowired Annotation to inject the Services Object into the Controller
*/
@RestController                  // return values are converted to JSON
@RequestMapping("/employeepayrollservice")        // common start of every URL here
@CrossOrigin                     // lets the Employee Payroll UI call from another port
public class EmployeePayrollController {

    @Autowired      // Spring injects the service object here
    private IEmployeePayrollService service;

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        return new ResponseEntity<>(new ResponseDTO("Get call success", service.getAll()), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Get call success for id: " + id, service.getById(id)), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@Valid @RequestBody EmployeePayrollDTO dto) {
        return new ResponseEntity<>(new ResponseDTO("Created data successfully", service.create(dto)), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable long id, @Valid @RequestBody EmployeePayrollDTO dto) {
        return new ResponseEntity<>(new ResponseDTO("Updated data successfully for id: " + id, service.update(id, dto)), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable long id) {
        service.delete(id);
        return new ResponseEntity<>(new ResponseDTO("Deleted data successfully for id: " + id, null), HttpStatus.OK);
    }
}
