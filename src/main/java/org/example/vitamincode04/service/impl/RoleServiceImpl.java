package org.example.vitamincode04.service.impl;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.RoleEntity;
import org.example.vitamincode04.mapper.RoleMapper;
import org.example.vitamincode04.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RoleServiceImpl implements RoleService {
    final private RoleMapper roleMapper;
    public List<RoleEntity> getAllRole(){
        return roleMapper.getAllRole();
    };

    public RoleEntity createNewRole(RoleEntity roleEntity){
        // 1. Gọi mapper, biến result sẽ nhận giá trị 1 (nếu insert 1 dòng thành công)
        int result = roleMapper.createRole(roleEntity);
        if (result > 0) {
            // 2. Lúc này, roleEntity đã được MyBatis tự động "thêm" ID mới vào
            // Bạn có thể return chính object này ra
            return roleEntity;
        }
        throw new RuntimeException("Tạo Role thất bại");
    }

    @Override
    public RoleEntity updateRole(RoleEntity roleEntity) {
        int result = roleMapper.updateRole(roleEntity);
        if (result > 0) {
            return roleEntity;
        }
        throw new RuntimeException("Cập nhật thất bại hoặc không tìm thấy ID = " + roleEntity.getId());
    }

    @Override
    public boolean deleteRoleById(Long id) {
        int result = roleMapper.deleteRoleById(id);
        return result > 0;
    }
}