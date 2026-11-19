package org.example.vitamincode04.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.vitamincode04.entity.RequestOfUser;
import org.example.vitamincode04.service.RequestOfUserService;

import java.util.List;
@Mapper
public interface RequestOfUserMapper {
    List<RequestOfUserService> selectAllRequestOfUser();
    int insertRequestOfUser(RequestOfUser objForm);
    int updateRequestOfUser(RequestOfUser objForm);
    int deleteRequestOfUser(@Param("id") Long id);
}
