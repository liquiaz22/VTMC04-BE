package org.example.vitamincode04.service;

import org.example.vitamincode04.entity.RoleEntity;

import java.util.List;

public interface RoleService {
    List<RoleEntity> getAllRole();
    RoleEntity createNewRole(RoleEntity roleEntity);
}
