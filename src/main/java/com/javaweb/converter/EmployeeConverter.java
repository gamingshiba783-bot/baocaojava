package com.javaweb.converter;

import com.javaweb.model.EmployeeDTO;
import com.javaweb.repository.EmployeeRepository;
import com.javaweb.repository.RoleRepository;
import com.javaweb.repository.entity.EmployeeEntity;
import com.javaweb.repository.entity.RoleEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmployeeConverter {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private RoleRepository roleRepository;

    public EmployeeDTO toEmployeeDTO(EmployeeEntity employeeEntity) {
        EmployeeDTO dto = modelMapper.map(employeeEntity, EmployeeDTO.class);

        dto.setId(employeeEntity.getId());
        dto.setEmployeecode(employeeEntity.getEmployeecode());
        dto.setFullname(employeeEntity.getFullname());
        dto.setDataofbirth(employeeEntity.getDataofbirth());
        dto.setGender(employeeEntity.getGender());
        dto.setAddress(employeeEntity.getAddress());
        dto.setPhone(employeeEntity.getPhone());
        dto.setEmail(employeeEntity.getEmail());
        dto.setHiredate(employeeEntity.getHiredate());
        dto.setStatus(employeeEntity.getStatus());
        if (employeeEntity.getRole() != null) {
            dto.setRoleId(employeeEntity.getRole().getId());
        }
        return dto;
    }

    public EmployeeEntity toInsertEmployee(EmployeeDTO dto) {
        EmployeeEntity e = new EmployeeEntity();
        e.setFullname(dto.getFullname());
        e.setDataofbirth(dto.getDataofbirth());
        e.setGender(dto.getGender());
        e.setAddress(dto.getAddress());
        e.setPhone(dto.getPhone());
        e.setEmail(dto.getEmail());
        e.setHiredate(dto.getHiredate());
        e.setStatus(dto.getStatus());
        e.setPassword(dto.getPassword());   // nên băm BCrypt
        e.setEmployeecode(dto.getEmployeecode() != null
                ? dto.getEmployeecode()
                : "NV" + System.currentTimeMillis() % 1000000); // mã tạm, tránh null/trùng
        e.setRole(roleRepository.findById(dto.getRoleId()).get());
        return e;
    }

    public EmployeeEntity toUpdateEmployee(EmployeeDTO employeeDTO) {
        EmployeeEntity employee = employeeRepository.findById(employeeDTO.getId()).get();

        // KHÔNG set employeecode: giữ nguyên mã cũ
        employee.setFullname(employeeDTO.getFullname());
        employee.setDataofbirth(employeeDTO.getDataofbirth());
        employee.setGender(employeeDTO.getGender());
        employee.setAddress(employeeDTO.getAddress());
        employee.setPhone(employeeDTO.getPhone());
        employee.setEmail(employeeDTO.getEmail());
        employee.setHiredate(employeeDTO.getHiredate());
        employee.setStatus(employeeDTO.getStatus());
        employee.setRole(roleRepository.findById(employeeDTO.getRoleId()).get());

        if (employeeDTO.getPassword() != null && !employeeDTO.getPassword().isEmpty()) {
            employee.setPassword(employeeDTO.getPassword());
        }
        return employee;
    }
}