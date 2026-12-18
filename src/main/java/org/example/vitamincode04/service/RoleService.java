package org.example.vitamincode04.service;

import org.example.vitamincode04.entity.RoleEntity;

import java.util.List;

public interface RoleService {
    List<RoleEntity> getAllRole();
    RoleEntity getRoleById(Long roleId);
    RoleEntity createNewRole(RoleEntity roleEntity);
    RoleEntity updateRole(Long roleId, RoleEntity roleEntity);
    RoleEntity deleteRole(Long roleId);
    List<RoleEntity> searchRoleByName(String name);
}
