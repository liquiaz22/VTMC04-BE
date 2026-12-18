package org.example.vitamincode04.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.entity.RequestOfUser;
import org.example.vitamincode04.exception.BadRequestException;
import org.example.vitamincode04.exception.NotFoundException;
import org.example.vitamincode04.mapper.RequestOfUserMapper;
import org.example.vitamincode04.service.RequestOfUserService;
import org.example.vitamincode04.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RequestOfUserServiceImpl implements RequestOfUserService {

    private static final String EMAIL_REGEX = "^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$";

    private final RequestOfUserMapper requestOfUserMapper;
    private final UserService userService;

    @Override
    public List<RequestOfUser> getAllRequestOfUser() {
        return requestOfUserMapper.selectAllRequestOfUser();
    }

    @Override
    public RequestOfUser getRequestOfUserById(Long requestId) {
        RequestOfUser request = requestOfUserMapper.selectRequestOfUserById(requestId);
        if (request == null) {
            throw new NotFoundException("Không tìm thấy Request có ID = " + requestId);
        }
        return request;
    }

    @Override
    public List<RequestOfUser> getRequestOfUserByUserId(Long userId) {
        userService.getUserById(userId);
        return requestOfUserMapper.selectRequestOfUserByUserId(userId);
    }

    @Override
    @Transactional
    public RequestOfUser insertRequestOfUser(RequestOfUser request) {
        validateRequest(request);
        request.setId(null);
        int result = requestOfUserMapper.insertRequestOfUser(request);
        if (result > 0) {
            return requestOfUserMapper.selectRequestOfUserById(request.getId());
        }
        throw new RuntimeException("Tạo Request thất bại");
    }

    @Override
    @Transactional
    public RequestOfUser updateRequestOfUser(Long requestId, RequestOfUser request) {
        if (requestId == null) {
            throw new BadRequestException("id của Request không được để trống");
        }
        validateRequest(request);
        getRequestOfUserById(requestId);
        request.setId(requestId);
        requestOfUserMapper.updateRequestOfUser(request);
        return requestOfUserMapper.selectRequestOfUserById(requestId);
    }

    @Override
    @Transactional
    public RequestOfUser deleteRequestOfUser(Long requestId) {
        RequestOfUser existing = getRequestOfUserById(requestId);
        requestOfUserMapper.deleteRequestOfUser(requestId);
        return existing;
    }

    @Override
    public List<RequestOfUser> searchRequestByKeyword(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new BadRequestException("keyword không được để trống");
        }
        return requestOfUserMapper.searchRequestByKeyword(keyword.trim());
    }

    private void validateRequest(RequestOfUser request) {
        if (request == null) {
            throw new BadRequestException("Dữ liệu Request không được để trống");
        }
        if (request.getUsername() == null || request.getUsername().isBlank()) {
            throw new BadRequestException("username không được để trống");
        }
        if (request.getEmail() == null || !request.getEmail().matches(EMAIL_REGEX)) {
            throw new BadRequestException("email không hợp lệ");
        }
        if (request.getQuestion() == null || request.getQuestion().isBlank()) {
            throw new BadRequestException("question không được để trống");
        }
        if (request.getUserProfileId() != null) {
            userService.getUserById(request.getUserProfileId());
        }
    }
}
