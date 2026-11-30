package com.javaweb.service.impl;

import com.javaweb.builder.EmployeeSearchBuilder;
import com.javaweb.converter.EmployeeConverter;
import com.javaweb.converter.EmployeeSearchConverter;
import com.javaweb.model.EmployeeDTO;
import com.javaweb.repository.EmployeeRepository;
import com.javaweb.repository.entity.EmployeeEntity;
import com.javaweb.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private EmployeeConverter employeeConverter;
    @Override
    public Map<Long, String> getemployee() {
        Map<Long, String> results = new LinkedHashMap<>();
        List<EmployeeEntity> employees = employeeRepository.findAll();
        for (EmployeeEntity employee : employees) {
            results.put(employee.getId(), employee.getFullname());
        }
        return results;
    }
    @Override
    public List<EmployeeDTO> findAll(Map<String, Object> params) {

        EmployeeSearchBuilder employeeSearchBuilder =
                new EmployeeSearchConverter().toEmployeeSearchBuilder(params);

        List<EmployeeEntity> employeeEntities =
                employeeRepository.findAll(employeeSearchBuilder);

        List<EmployeeDTO> results = new ArrayList<>();

        for (EmployeeEntity item : employeeEntities) {
            results.add(employeeConverter.toEmployeeDTO(item));
        }

        return results;
    }
    @Override
    @Transactional
    public void insertEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employee =
                employeeConverter.toInsertEmployee(employeeDTO);

        employeeRepository.save(employee);
    }
    @Override
    @Transactional
    public void updateEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employee =
                employeeConverter.toUpdateEmployee(employeeDTO);
        employeeRepository.save(employee);
    }
    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    @Override
    public EmployeeDTO findEmployeeById(Long id) {
        EmployeeEntity employee = employeeRepository.findById(id).get();
        return employeeConverter.toEmployeeDTO(employee);
    }
    @Override
    public Long countEmployee() {
        return employeeRepository.count();
    }
}