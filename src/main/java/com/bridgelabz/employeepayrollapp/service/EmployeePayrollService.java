package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import java.util.List;
import org.springframework.stereotype.Service;

/*
Introducing Services Layer in Employee Payroll App
- The Services Layer manages the Model, not the Controller
- Use Autowired Annotation to inject the Services Object into the Controller
*/
@Service      // Spring creates one object of this class and injects it where needed
public class EmployeePayrollService implements IEmployeePayrollService {

    @Override
    public List<EmployeePayrollData> getAll() {
        return List.of(new EmployeePayrollData(1, new EmployeePayrollDTO("Lisa", 2000L)));
    }

    @Override
    public EmployeePayrollData getById(long id) {
        return new EmployeePayrollData(id, new EmployeePayrollDTO("Lisa", 2000L));
    }

    @Override
    public EmployeePayrollData create(EmployeePayrollDTO dto) {
        return new EmployeePayrollData(1, dto);      // not stored yet
    }

    @Override
    public EmployeePayrollData update(long id, EmployeePayrollDTO dto) {
        return new EmployeePayrollData(id, dto);     // not stored yet
    }

    @Override
    public void delete(long id) {
        // nothing is stored yet, so nothing to delete
    }
}
