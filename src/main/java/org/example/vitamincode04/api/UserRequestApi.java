package org.example.vitamincode04.api;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.dto.ApiResponse;
import org.example.vitamincode04.entity.RequestOfUser;
import org.example.vitamincode04.service.RequestOfUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class UserRequestApi {

    private final RequestOfUserService requestOfUserService;

    @GetMapping({"/user-requests", "/request/user-request-list"})
    public ResponseEntity<ApiResponse<List<RequestOfUser>>> getAllRequests(
            @RequestParam(required = false) Long userId) {
        List<RequestOfUser> requests = userId == null
                ? requestOfUserService.getAllRequestOfUser()
                : requestOfUserService.getRequestOfUserByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(requests));
    }

    @GetMapping("/user-requests/{requestId}")
    public ResponseEntity<ApiResponse<RequestOfUser>> getRequestById(@PathVariable Long requestId) {
        return ResponseEntity.ok(ApiResponse.success(
                requestOfUserService.getRequestOfUserById(requestId)));
    }

    @GetMapping({"/user-requests/search", "/request/search"})
    public ResponseEntity<ApiResponse<List<RequestOfUser>>> searchRequests(
            @RequestParam String keyword) {
        return ResponseEntity.ok(ApiResponse.success(
                requestOfUserService.searchRequestByKeyword(keyword)));
    }

    @PostMapping({"/user-requests", "/request/insert-request"})
    public ResponseEntity<ApiResponse<RequestOfUser>> createRequest(
            @RequestBody RequestOfUser request) {
        RequestOfUser savedRequest = requestOfUserService.insertRequestOfUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED.value(),
                        "Tạo Request thành công", savedRequest));
    }

    @PutMapping("/user-requests/{requestId}")
    public ResponseEntity<ApiResponse<RequestOfUser>> updateRequest(
            @PathVariable Long requestId,
            @RequestBody RequestOfUser request) {
        RequestOfUser updatedRequest =
                requestOfUserService.updateRequestOfUser(requestId, request);
        return ResponseEntity.ok(ApiResponse.success(
                200, "Cập nhật Request thành công", updatedRequest));
    }

    @PutMapping("/request/update-request")
    public ResponseEntity<ApiResponse<RequestOfUser>> updateRequestLegacy(
            @RequestBody RequestOfUser request) {
        RequestOfUser updatedRequest =
                requestOfUserService.updateRequestOfUser(request.getId(), request);
        return ResponseEntity.ok(ApiResponse.success(
                200, "Cập nhật Request thành công", updatedRequest));
    }

    @DeleteMapping({"/user-requests/{requestId}", "/request/delete-request/{requestId}"})
    public ResponseEntity<ApiResponse<RequestOfUser>> deleteRequest(
            @PathVariable Long requestId) {
        RequestOfUser deletedRequest =
                requestOfUserService.deleteRequestOfUser(requestId);
        return ResponseEntity.ok(ApiResponse.success(
                200, "Xóa Request thành công", deletedRequest));
    }
}
