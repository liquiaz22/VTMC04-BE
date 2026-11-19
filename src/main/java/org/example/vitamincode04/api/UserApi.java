package org.example.vitamincode04.api;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.UserEntity;
import org.example.vitamincode04.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/users")
    public ResponseEntity<UserEntity> doPostUserEntity( @RequestBody UserEntity userEntity){
        UserEntity savedUser = userService.createNewUser(userEntity);
        return ResponseEntity.ok(savedUser);
    }

    @PutMapping("/users")
    public ResponseEntity<UserEntity> doPutUserEntity(@RequestBody UserEntity userEntity){
        UserEntity updatedUser = userService.updateUser(userEntity);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> doDeleteUserEntity(@PathVariable Long id) {
        boolean deleted = userService.deleteUserById(id);
        if (deleted) {
            return ResponseEntity.ok("Xóa thành công User có ID = " + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy User có ID = " + id);
        }
    }

}
