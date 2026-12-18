package org.example.vitamincode04.service;

import org.example.vitamincode04.entity.UserEntity;

import java.util.List;

public interface UserService {
    List<UserEntity> getAllUser();
    UserEntity getUserById(Long userId);
    List<UserEntity> getUsersByRoleId(Long roleId);
    UserEntity createUser(UserEntity userEntity);
    UserEntity updateUser(Long userId, UserEntity userEntity);
    UserEntity deleteUser(Long userId);
    List<UserEntity> searchUserByName(String name);
}
