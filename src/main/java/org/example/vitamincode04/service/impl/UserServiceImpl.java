package org.example.vitamincode04.service.impl;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.UserEntity;
import org.example.vitamincode04.mapper.UserMapper;
import org.example.vitamincode04.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    final private UserMapper userMapper;
    @Override
    public List<UserEntity> getAllUser(){
        return userMapper.getAllUser();
    }

    @Override
    public UserEntity createNewUser(UserEntity userEntity) {
        int result = userMapper.createUser(userEntity);
        if (result > 0) {
            return userEntity;
        }
        throw new RuntimeException("Tạo User thất bại");
    }

    @Override
    public UserEntity updateUser(UserEntity userEntity) {
        int result = userMapper.updateUser(userEntity);
        if (result > 0) {
            return userEntity;
        }
        throw new RuntimeException("Cập nhật thất bại hoặc không tìm thấy ID = " + userEntity.getId());
    }

    @Override
    public boolean deleteUserById(Long id) {
        int result = userMapper.deleteUserById(id);
        return result > 0;
    }
}
