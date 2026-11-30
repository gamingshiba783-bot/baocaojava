package com.javaweb.service.impl;

import com.javaweb.builder.RoleSearchBuilder;
import com.javaweb.converter.RoleConverter;
import com.javaweb.converter.RoleSearchConverter;
import com.javaweb.model.RoleDTO;
import com.javaweb.repository.RoleRepository;
import com.javaweb.repository.entity.RoleEntity;
import com.javaweb.service.RoleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RoleSeviceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RoleConverter roleConverter;

    @Override
    public Map<Long, String> getRole() {

        Map<Long, String> results = new LinkedHashMap<>();

        List<RoleEntity> roles = roleRepository.findAll();

        for (RoleEntity role : roles) {
            results.put(role.getId(), role.getRolename());
        }

        return results;
    }

    @Override
    public List<RoleDTO> findAll(Map<String, Object> params) {

        RoleSearchBuilder roleSearchBuilder =
                new RoleSearchConverter()
                        .toRoleSearchBuilder(params);

        List<RoleEntity> roleEntities =
                roleRepository.findAll(roleSearchBuilder);

        List<RoleDTO> results = new ArrayList<>();

        for (RoleEntity item : roleEntities) {
            results.add(roleConverter.toRoleDTO(item));
        }

        return results;
    }

    @Override
    @Transactional
    public void insertRole(RoleDTO roleDTO) {

        RoleEntity role =
                roleConverter.toInsertRole(roleDTO);

        roleRepository.save(role);
    }

    @Override
    @Transactional
    public void updateRole(RoleDTO roleDTO) {

        RoleEntity role =
                roleConverter.toUpdateRole(roleDTO);

        roleRepository.save(role);
    }

    @Override
    @Transactional
    public void deleteRole(Long id) {

        roleRepository.deleteById(id);
    }

    @Override
    public RoleDTO findRoleById(Long id) {

        RoleEntity role =
                roleRepository.findById(id).get();

        return roleConverter.toRoleDTO(role);
    }

    @Override
    public Long countRole() {

        return roleRepository.count();
    }
}