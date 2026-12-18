package org.example.vitamincode04.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.vitamincode04.entity.UserEntity;

import java.util.List;

@Mapper
public interface UserMapper {
    List<UserEntity> getAllUser();
    UserEntity getUserById(@Param("id") Long userId);
    List<UserEntity> getUsersByRoleId(@Param("roleId") Long roleId);
    int createUser(UserEntity userEntity);
    int updateUser(UserEntity userEntity);
    int deleteUser(@Param("id") Long userId);
    List<UserEntity> searchUserByName(@Param("name") String name);
}
