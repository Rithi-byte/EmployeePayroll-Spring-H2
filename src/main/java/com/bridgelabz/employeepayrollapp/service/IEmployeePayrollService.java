package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import java.util.List;

// What the service can do; the controller only knows this interface
public interface IEmployeePayrollService {
    List<EmployeePayrollData> getAll();

    EmployeePayrollData getById(long id);

    EmployeePayrollData create(EmployeePayrollDTO dto);

    EmployeePayrollData update(long id, EmployeePayrollDTO dto);

    void delete(long id);
}
