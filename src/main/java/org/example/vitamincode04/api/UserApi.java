package org.example.vitamincode04.api;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.dto.ApiResponse;
import org.example.vitamincode04.entity.UserEntity;
import org.example.vitamincode04.service.UserService;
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
@RequestMapping("/api/users")
public class UserApi {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserEntity>>> getAllUsers(
            @RequestParam(required = false) Long roleId) {
        List<UserEntity> users = roleId == null
                ? userService.getAllUser()
                : userService.getUsersByRoleId(roleId);
        return ResponseEntity.ok(ApiResponse.success(users));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserEntity>> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(ApiResponse.success(userService.getUserById(userId)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<UserEntity>>> searchUsers(@RequestParam String name) {
        return ResponseEntity.ok(ApiResponse.success(userService.searchUserByName(name)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserEntity>> createUser(@RequestBody UserEntity userEntity) {
        UserEntity savedUser = userService.createUser(userEntity);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED.value(), "Tạo User thành công", savedUser));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserEntity>> updateUser(
            @PathVariable Long userId,
            @RequestBody UserEntity userEntity) {
        UserEntity updatedUser = userService.updateUser(userId, userEntity);
        return ResponseEntity.ok(ApiResponse.success(200, "Cập nhật User thành công", updatedUser));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserEntity>> deleteUser(@PathVariable Long userId) {
        UserEntity deletedUser = userService.deleteUser(userId);
        return ResponseEntity.ok(ApiResponse.success(200, "Xóa User thành công", deletedUser));
    }
}
