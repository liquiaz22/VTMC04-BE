package org.example.vitamincode04.api;

import lombok.RequiredArgsConstructor;
import org.example.vitamincode04.entity.RequestOfUser;
import org.example.vitamincode04.service.RequestOfUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/request")
public class UserRequestListApi {

    private final RequestOfUserService requestOfUserService;

    @GetMapping("/user-request-list")
    public ResponseEntity<List<RequestOfUserService>> doGetUserRequestList(){
        return ResponseEntity.ok(requestOfUserService.getAllRequestOfUser());
    }
    @PostMapping("/insert-request")
    public ResponseEntity<RequestOfUser> doPostInsertRequest(@RequestBody RequestOfUser objForm) {
        RequestOfUser saved = requestOfUserService.insertRequestOfUser(objForm);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @PutMapping("/update-request")
    public ResponseEntity<RequestOfUser> doPutUpdateRequest(@RequestBody RequestOfUser objForm) {
        RequestOfUser updated = requestOfUserService.updateRequestOfUser(objForm);
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/delete-request/{id}")
    public ResponseEntity<String> doDeleteRequest(@PathVariable Long id) {
        boolean deleted = requestOfUserService.deleteRequestOfUser(id);
        if (deleted) {
            return ResponseEntity.ok("Xóa thành công Request có ID = " + id);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy Request có ID = " + id);
    }
}
