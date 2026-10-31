package org.example.vitamincode04.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.vitamincode04.service.RequestOfUser;

import java.util.List;
@Mapper
public interface RequestOfUserMapper {
    List<RequestOfUser> selectAllRequestOfUser();
}
