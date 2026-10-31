package org.example.vitamincode04.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.mapper.RequestOfUserMapper;
import org.example.vitamincode04.service.RequestOfUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class RequestOfUserImpl implements RequestOfUser {

    private final RequestOfUserMapper requestOfUserMapper;

    @Override
    public List<RequestOfUser> getAllRequestOfUser(){
        return requestOfUserMapper.selectAllRequestOfUser();
    };
}
