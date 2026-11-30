package com.javaweb.service;

import com.javaweb.model.RoleDTO;

import java.util.List;
import java.util.Map;

public interface RoleService {

    Map<Long, String> getRole();

    List<RoleDTO> findAll(Map<String, Object> params);

    void insertRole(RoleDTO roleDTO);

    void updateRole(RoleDTO roleDTO);

    void deleteRole(Long id);

    RoleDTO findRoleById(Long id);

    Long countRole();
}