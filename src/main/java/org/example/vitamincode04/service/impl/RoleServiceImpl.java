package org.example.vitamincode04.service.impl;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.RoleEntity;
import org.example.vitamincode04.exception.BadRequestException;
import org.example.vitamincode04.exception.NotFoundException;
import org.example.vitamincode04.mapper.RoleMapper;
import org.example.vitamincode04.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleMapper roleMapper;

    @Override
    public List<RoleEntity> getAllRole() {
        return roleMapper.getAllRole();
    }

    @Override
    public RoleEntity getRoleById(Long roleId) {
        RoleEntity role = roleMapper.getRoleById(roleId);
        if (role == null) {
            throw new NotFoundException("Không tìm thấy Role có ID = " + roleId);
        }
        return role;
    }

    @Override
    @Transactional
    public RoleEntity createNewRole(RoleEntity roleEntity) {
        validateRole(roleEntity);
        roleEntity.setId(null);
        int result = roleMapper.createRole(roleEntity);
        if (result > 0) {
            return roleEntity;
        }
        throw new RuntimeException("Tạo Role thất bại");
    }

    @Override
    @Transactional
    public RoleEntity updateRole(Long roleId, RoleEntity roleEntity) {
        validateRole(roleEntity);
        getRoleById(roleId);
        roleEntity.setId(roleId);
        roleMapper.updateRole(roleEntity);
        return roleMapper.getRoleById(roleId);
    }

    @Override
    @Transactional
    public RoleEntity deleteRole(Long roleId) {
        RoleEntity existing = getRoleById(roleId);
        roleMapper.deleteRole(roleId);
        return existing;
    }

    @Override
    public List<RoleEntity> searchRoleByName(String name) {
        if (name == null || name.isBlank()) {
            throw new BadRequestException("name không được để trống");
        }
        return roleMapper.searchRoleByName(name.trim());
    }

    private void validateRole(RoleEntity roleEntity) {
        if (roleEntity == null) {
            throw new BadRequestException("Dữ liệu Role không được để trống");
        }
        if (roleEntity.getRoleName() == null || roleEntity.getRoleName().isBlank()) {
            throw new BadRequestException("roleName không được để trống");
        }
    }
}
