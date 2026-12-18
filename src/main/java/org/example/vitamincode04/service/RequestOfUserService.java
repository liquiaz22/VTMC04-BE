package org.example.vitamincode04.service;

import org.example.vitamincode04.entity.RequestOfUser;

import java.util.List;

public interface RequestOfUserService {
    List<RequestOfUser> getAllRequestOfUser();
    RequestOfUser getRequestOfUserById(Long requestId);
    List<RequestOfUser> getRequestOfUserByUserId(Long userId);
    RequestOfUser insertRequestOfUser(RequestOfUser request);
    RequestOfUser updateRequestOfUser(Long requestId, RequestOfUser request);
    RequestOfUser deleteRequestOfUser(Long requestId);
    List<RequestOfUser> searchRequestByKeyword(String keyword);
}
