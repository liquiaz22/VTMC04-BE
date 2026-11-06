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
}
