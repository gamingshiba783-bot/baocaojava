package com.javaweb.repository;

import com.javaweb.repository.custom.EmployeeRepositoryCustom;
import com.javaweb.repository.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long>, EmployeeRepositoryCustom {
}