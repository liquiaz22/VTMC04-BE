package org.example.vitamincode04.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.entity.RequestOfUser;
import org.example.vitamincode04.mapper.RequestOfUserMapper;
import org.example.vitamincode04.service.RequestOfUserService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class RequestOfUserServiceImpl implements RequestOfUserService {

    private final RequestOfUserMapper requestOfUserMapper;

    @Override
    public List<RequestOfUserService> getAllRequestOfUser(){
        return requestOfUserMapper.selectAllRequestOfUser();
    };

    @Override
    public RequestOfUser insertRequestOfUser(RequestOfUser objForm) {
        int result = requestOfUserMapper.insertRequestOfUser(objForm);
        if (result > 0) {
            return objForm;
        }
        throw new RuntimeException("Tạo Request thất bại");
    }
    @Override
    public RequestOfUser updateRequestOfUser(RequestOfUser objForm) {
        int result = requestOfUserMapper.updateRequestOfUser(objForm);
        if (result > 0) {
            return objForm;
        }
        throw new RuntimeException("Cập nhật thất bại hoặc không tìm thấy ID = " + objForm.getId());
    }
    @Override
    public boolean deleteRequestOfUser(Long id) {
        int result = requestOfUserMapper.deleteRequestOfUser(id);
        return result > 0;
    }
}
