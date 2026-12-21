package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.ResponseDTO;
import java.util.Map;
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
Create a Rest Controller to demonstrate the various HTTP Methods
- Test the REST Calls using CURL
- Establish the connectivity and ensure data is transmitted in REST Calls
*/
@RestController                  // return values are converted to JSON
@RequestMapping("/employeepayrollservice")        // common start of every URL here
@CrossOrigin                     // lets the Employee Payroll UI call from another port
public class EmployeePayrollController {

    @GetMapping({"", "/"})
    public ResponseEntity<ResponseDTO> getAll() {
        return new ResponseEntity<>(new ResponseDTO("Get call success", null), HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getById(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Get call success for id: " + id, null), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> create(@RequestBody Map<String, Object> body) {
        return new ResponseEntity<>(new ResponseDTO("Created data successfully", body), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable long id, @RequestBody Map<String, Object> body) {
        return new ResponseEntity<>(new ResponseDTO("Updated data successfully for id: " + id, body), HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable long id) {
        return new ResponseEntity<>(new ResponseDTO("Deleted data successfully for id: " + id, null), HttpStatus.OK);
    }
}
