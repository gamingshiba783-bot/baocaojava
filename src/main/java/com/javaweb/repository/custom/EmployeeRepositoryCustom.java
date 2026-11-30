package com.javaweb.repository.custom;

import com.javaweb.builder.EmployeeSearchBuilder;
import com.javaweb.repository.entity.EmployeeEntity;

import java.util.List;

public interface EmployeeRepositoryCustom {

    List<EmployeeEntity> findAll(EmployeeSearchBuilder employeeSearchBuilder);

}