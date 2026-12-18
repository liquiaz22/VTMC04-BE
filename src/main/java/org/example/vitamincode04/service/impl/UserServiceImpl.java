package org.example.vitamincode04.service.impl;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.UserEntity;
import org.example.vitamincode04.exception.BadRequestException;
import org.example.vitamincode04.exception.NotFoundException;
import org.example.vitamincode04.mapper.UserMapper;
import org.example.vitamincode04.service.RoleService;
import org.example.vitamincode04.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";

    private final UserMapper userMapper;
    private final RoleService roleService;

    @Override
    public List<UserEntity> getAllUser() {
        return userMapper.getAllUser();
    }

    @Override
    public UserEntity getUserById(Long userId) {
        UserEntity user = userMapper.getUserById(userId);
        if (user == null) {
            throw new NotFoundException("Không tìm thấy User có ID = " + userId);
        }
        return user;
    }

    @Override
    public List<UserEntity> getUsersByRoleId(Long roleId) {
        roleService.getRoleById(roleId);
        return userMapper.getUsersByRoleId(roleId);
    }

    @Override
    @Transactional
    public UserEntity createUser(UserEntity userEntity) {
        validateUser(userEntity);
        userEntity.setId(null);
        int result = userMapper.createUser(userEntity);
        if (result > 0) {
            return userMapper.getUserById(userEntity.getId());
        }
        throw new RuntimeException("Tạo User thất bại");
    }

    @Override
    @Transactional
    public UserEntity updateUser(Long userId, UserEntity userEntity) {
        validateUser(userEntity);
        getUserById(userId);
        userEntity.setId(userId);
        userMapper.updateUser(userEntity);
        return userMapper.getUserById(userId);
    }

    @Override
    @Transactional
    public UserEntity deleteUser(Long userId) {
        UserEntity existing = getUserById(userId);
        userMapper.deleteUser(userId);
        return existing;
    }

    @Override
    public List<UserEntity> searchUserByName(String name) {
        if (name == null || name.isBlank()) {
            throw new BadRequestException("name không được để trống");
        }
        return userMapper.searchUserByName(name.trim());
    }

    private void validateUser(UserEntity userEntity) {
        if (userEntity == null) {
            throw new BadRequestException("Dữ liệu User không được để trống");
        }
        if (userEntity.getUserName() == null || userEntity.getUserName().isBlank()) {
            throw new BadRequestException("userName không được để trống");
        }
        if (userEntity.getEmail() == null || !userEntity.getEmail().matches(EMAIL_REGEX)) {
            throw new BadRequestException("email không hợp lệ");
        }
        if (userEntity.getRole() == null || userEntity.getRole().getId() == null) {
            throw new BadRequestException("role.id không được để trống");
        }
        roleService.getRoleById(userEntity.getRole().getId());
    }
}
