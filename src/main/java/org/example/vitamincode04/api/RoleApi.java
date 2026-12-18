package org.example.vitamincode04.api;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.dto.ApiResponse;
import org.example.vitamincode04.entity.RoleEntity;
import org.example.vitamincode04.service.RoleService;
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
@RequestMapping("/api/roles")
public class RoleApi {

    private final RoleService roleService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleEntity>>> getAllRoles() {
        return ResponseEntity.ok(ApiResponse.success(roleService.getAllRole()));
    }

    @GetMapping("/{roleId}")
    public ResponseEntity<ApiResponse<RoleEntity>> getRoleById(@PathVariable Long roleId) {
        return ResponseEntity.ok(ApiResponse.success(roleService.getRoleById(roleId)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<RoleEntity>>> searchRoles(@RequestParam String name) {
        return ResponseEntity.ok(ApiResponse.success(roleService.searchRoleByName(name)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleEntity>> createRole(@RequestBody RoleEntity roleEntity) {
        RoleEntity savedRole = roleService.createNewRole(roleEntity);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED.value(), "Tạo Role thành công", savedRole));
    }

    @PutMapping("/{roleId}")
    public ResponseEntity<ApiResponse<RoleEntity>> updateRole(
            @PathVariable Long roleId,
            @RequestBody RoleEntity roleEntity) {
        RoleEntity updatedRole = roleService.updateRole(roleId, roleEntity);
        return ResponseEntity.ok(ApiResponse.success(200, "Cập nhật Role thành công", updatedRole));
    }

    @DeleteMapping("/{roleId}")
    public ResponseEntity<ApiResponse<RoleEntity>> deleteRole(@PathVariable Long roleId) {
        RoleEntity deletedRole = roleService.deleteRole(roleId);
        return ResponseEntity.ok(ApiResponse.success(200, "Xóa Role thành công", deletedRole));
    }
}
