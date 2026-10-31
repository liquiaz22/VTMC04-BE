package org.example.vitamincode04.api;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.service.RequestOfUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/request")
public class UserRequestListApi {

    final RequestOfUser requestOfUser;

    @GetMapping("/user-request-list")
    public ResponseEntity<List<RequestOfUser>> doGetUserRequestList(){
        return ResponseEntity.ok(requestOfUser.getAllRequestOfUser());
    }
}
