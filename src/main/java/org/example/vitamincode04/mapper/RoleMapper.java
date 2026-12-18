package org.example.vitamincode04.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.vitamincode04.entity.RoleEntity;

import java.util.List;

@Mapper
public interface RoleMapper {
    List<RoleEntity> getAllRole();
    RoleEntity getRoleById(@Param("id") Long roleId);
    int createRole(RoleEntity roleEntity);
    int updateRole(RoleEntity roleEntity);
    int deleteRole(@Param("id") Long roleId);
    List<RoleEntity> searchRoleByName(@Param("name") String name);
}
