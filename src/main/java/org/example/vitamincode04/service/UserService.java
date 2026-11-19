package org.example.vitamincode04.service;

import org.example.vitamincode04.entity.UserEntity;

import java.util.List;

public interface UserService {
    List<UserEntity> getAllUser();

    UserEntity createNewUser(UserEntity userEntity);

    UserEntity updateUser(UserEntity userEntity);
    boolean deleteUserById(Long id);
}
