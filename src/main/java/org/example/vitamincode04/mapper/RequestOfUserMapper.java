package org.example.vitamincode04.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.example.vitamincode04.entity.RequestOfUser;

import java.util.List;
@Mapper
public interface RequestOfUserMapper {
    List<RequestOfUser> selectAllRequestOfUser();
    RequestOfUser selectRequestOfUserById(@Param("id") Long requestId);
    List<RequestOfUser> selectRequestOfUserByUserId(@Param("userProfileId") Long userProfileId);
    int insertRequestOfUser(RequestOfUser request);
    int updateRequestOfUser(RequestOfUser request);
    int deleteRequestOfUser(@Param("id") Long requestId);
    List<RequestOfUser> searchRequestByKeyword(@Param("keyword") String keyword);
}
