package org.example.vitamincode04.controller;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.dto.ApiResponse;
import org.example.vitamincode04.entity.RequestOfUser;
import org.example.vitamincode04.service.RequestOfUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/hello")
public class HelloRestController {

    private final RequestOfUserService requestOfUserService;

    @GetMapping("/listrequest")
    public ResponseEntity<ApiResponse<List<RequestOfUser>>> getRequests() {
        return ResponseEntity.ok(ApiResponse.success(
                requestOfUserService.getAllRequestOfUser()));
    }

    @PostMapping("/insert-request")
    public ResponseEntity<ApiResponse<RequestOfUser>> insertRequest(
            @RequestBody RequestOfUser request) {
        RequestOfUser savedRequest =
                requestOfUserService.insertRequestOfUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED.value(),
                        "Tạo Request thành công", savedRequest));
    }
}
