package com.javaweb.converter;

import com.javaweb.model.RoleDTO;
import com.javaweb.repository.RoleRepository;
import com.javaweb.repository.entity.RoleEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RoleConverter {

    @Autowired
    private RoleRepository roleRepository;

    // Entity -> DTO
    public RoleDTO toRoleDTO(RoleEntity roleEntity) {

        RoleDTO dto = new RoleDTO();

        dto.setId(roleEntity.getId());
        dto.setRolename(roleEntity.getRolename());
        dto.setDescription(roleEntity.getDescription());

        return dto;
    }

    // DTO -> Entity khi thêm
    public RoleEntity toInsertRole(RoleDTO roleDTO) {

        RoleEntity role = new RoleEntity();

        role.setRolename(roleDTO.getRolename());
        role.setDescription(roleDTO.getDescription());

        return role;
    }

    // DTO -> Entity khi cập nhật
    public RoleEntity toUpdateRole(RoleDTO roleDTO) {

        RoleEntity role = roleRepository
                .findById(roleDTO.getId()).get();

        role.setRolename(roleDTO.getRolename());
        role.setDescription(roleDTO.getDescription());

        return role;
    }
}