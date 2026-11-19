package org.example.vitamincode04.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.vitamincode04.entity.RoleEntity;
import org.example.vitamincode04.entity.UserEntity;

import java.util.List;

@Mapper
public interface RoleMapper {
    List<RoleEntity> getAllRole();
    int createRole(RoleEntity roleEntity);
    int updateRole(RoleEntity roleEntity);
    int deleteRoleById(@Param("id") Long id);
}
