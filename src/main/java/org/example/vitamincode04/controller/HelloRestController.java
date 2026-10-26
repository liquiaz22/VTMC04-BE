package org.example.vitamincode04.controller;


import org.example.vitamincode04.entity.RequestOfUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/api/hello")
public class HelloRestController {

    static List<RequestOfUser> requestOfUsers = new ArrayList<>();

    @GetMapping({"/listrequest"})
    public ResponseEntity<?> doGetMappingListRequest(){
        return ResponseEntity.ok(requestOfUsers);
    }

    @PostMapping("/insert-request")
    public ResponseEntity<?> doPostMappingInsertRequest(@RequestBody RequestOfUser objForm){
        requestOfUsers.add(objForm);
        return ResponseEntity.ok(requestOfUsers);
    }

}
