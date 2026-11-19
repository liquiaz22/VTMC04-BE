package org.example.vitamincode04.service;

import org.example.vitamincode04.entity.RequestOfUser;

import java.util.List;

public interface RequestOfUserService {
    List<RequestOfUserService> getAllRequestOfUser();
    RequestOfUser insertRequestOfUser(RequestOfUser objForm);
    RequestOfUser updateRequestOfUser(RequestOfUser objForm);
    boolean deleteRequestOfUser(Long id);
}
