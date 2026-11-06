package org.example.vitamincode04.api;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.UserEntity;
import org.example.vitamincode04.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class UserApi {

    private final UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserEntity>> doGetAllUsers(){
        return ResponseEntity.ok(userService.getAllUser());
    }
}
