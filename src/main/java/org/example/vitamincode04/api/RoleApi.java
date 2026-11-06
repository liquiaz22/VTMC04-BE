package org.example.vitamincode04.api;

import lombok.AllArgsConstructor;
import org.example.vitamincode04.entity.RoleEntity;
import org.example.vitamincode04.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class RoleApi {

    private final RoleService roleService;

    @GetMapping("/roles")
    public ResponseEntity<List<RoleEntity>> doGetAllRoleEntity(){
        return ResponseEntity.ok(roleService.getAllRole());
    };

    @PostMapping("/roles")
    public ResponseEntity<RoleEntity> doPostRoleEntity(@RequestBody RoleEntity roleEntity){
        RoleEntity savedRole = roleService.createNewRole(roleEntity);
        // Trả về mã trạng thái 200 OK cùng với dữ liệu vừa được lưu
        // (Nếu chuẩn xác nhất cho thao tác Create thì bạn có thể dùng HttpStatus.CREATED - 201)
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRole);
    }
}
