package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.exception.EmployeeNotFoundException;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

/*
Ability for the Services Layer to store the Employee Payroll Data
- Store the data in Memory as a List
- Test GET, GET by ID, POST, PUT to Update by ID, and DELETE using CURL
*/
@Service      // Spring creates one object of this class and injects it where needed
public class EmployeePayrollService implements IEmployeePayrollService {

    // Data is kept in memory, so it is cleared when the app stops.
    // CopyOnWriteArrayList is safe when several requests arrive at the same time
    private final List<EmployeePayrollData> dataList = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<EmployeePayrollData> getAll() {
        return dataList;
    }

    @Override
    public EmployeePayrollData getById(long id) {
        return dataList.stream()
                .filter(data -> data.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeeNotFoundException(id));      // 404
    }

    @Override
    public EmployeePayrollData create(EmployeePayrollDTO dto) {
        EmployeePayrollData data = new EmployeePayrollData(nextId.getAndIncrement(), dto);
        dataList.add(data);
        return data;
    }

    @Override
    public EmployeePayrollData update(long id, EmployeePayrollDTO dto) {
        EmployeePayrollData data = getById(id);      // 404 if it does not exist
        data.updateData(dto);
        return data;
    }

    @Override
    public void delete(long id) {
        dataList.remove(getById(id));      // 404 if it does not exist
    }
}
