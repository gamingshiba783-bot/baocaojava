package com.javaweb.service;

import com.javaweb.model.EmployeeDTO;

import java.util.List;
import java.util.Map;

public interface EmployeeService {
    Map<Long, String> getemployee();
    List<EmployeeDTO> findAll(Map<String, Object> params);
    void insertEmployee(EmployeeDTO employeeDTO);
    void updateEmployee(EmployeeDTO employeeDTO);
    void deleteEmployee(Long id);
    EmployeeDTO findEmployeeById(Long id);
    Long countEmployee();
}