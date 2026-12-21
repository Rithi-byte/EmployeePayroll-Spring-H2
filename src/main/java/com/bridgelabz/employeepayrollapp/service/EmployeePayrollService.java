package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.exception.EmployeePayrollException;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/*
Ability to throw User Friendly Errors in case Employee Id is not found in Employee Payroll App
- Define a Custom Exception and throw it when the Id is passed as parameter
- Handle such Exceptions in @ExceptionHandler method for EmployeePayrollException class
*/
@Slf4j        // Lombok adds: private static final Logger log
@Service      // Spring creates one object of this class and injects it where needed
public class EmployeePayrollService implements IEmployeePayrollService {

    // Data is kept in memory, so it is cleared when the app stops.
    // CopyOnWriteArrayList is safe when several requests arrive at the same time
    private final List<EmployeePayrollData> dataList = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<EmployeePayrollData> getAll() {
        log.debug("Returning {} records", dataList.size());
        return dataList;
    }

    @Override
    public EmployeePayrollData getById(long id) {
        return dataList.stream()
                .filter(data -> data.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EmployeePayrollException("Employee with id " + id + " not found"));
    }

    @Override
    public EmployeePayrollData create(EmployeePayrollDTO dto) {
        EmployeePayrollData data = new EmployeePayrollData(nextId.getAndIncrement(), dto);
        dataList.add(data);
        log.debug("Added data with id {}: {}", data.getId(), data);
        return data;
    }

    @Override
    public EmployeePayrollData update(long id, EmployeePayrollDTO dto) {
        EmployeePayrollData data = getById(id);      // error if it does not exist
        data.updateData(dto);
        log.debug("Updated data with id {}: {}", id, data);
        return data;
    }

    @Override
    public void delete(long id) {
        dataList.remove(getById(id));      // error if it does not exist
        log.debug("Deleted data with id {}", id);
    }
}
