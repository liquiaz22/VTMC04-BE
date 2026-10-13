package org.example.vitamincode04.controller;


import org.example.vitamincode04.entity.RequestOfUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
//@CrossOrigin(origins = "*")
@RequestMapping("/api/hello")
public class HelloRestController {
    @GetMapping({"/listrequest"})
    public ResponseEntity<?> doGetMappingListRequest(){
        List<RequestOfUser> requestOfUsers = Arrays.asList(
                new RequestOfUser("Quốc Đạt", "datbui185@gmail.com", "Tôi muốn quản lý 100 phòng."),
                new RequestOfUser("Thành Hưng", "thanhung@gmail.com", "Tôi muốn quản lý 50 phòng."),
                new RequestOfUser("Quỳnh Anh", "quynhanh@gmail.com", "Tôi muốn quản lý 10 phòng.")
        );
        return ResponseEntity.ok(requestOfUsers);
    }
}
