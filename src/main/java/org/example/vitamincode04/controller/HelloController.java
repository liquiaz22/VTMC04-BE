package org.example.vitamincode04.controller;

import org.example.vitamincode04.entity.RequestOfUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class HelloController {
    @GetMapping({"/", "/hello"})
    public String doGetMappingHello(){
        return "index";
    }

    @GetMapping({"/listrequest"})
    public String doGetMappingListRequest(Model model){
        List<RequestOfUser> requestOfUsers = Arrays.asList(
                new RequestOfUser("Quốc Đạt", "datbui185@gmail.com", "Tôi muốn quản lý 100 phòng."),
                new RequestOfUser("Thành Hưng", "thanhung@gmail.com", "Tôi muốn quản lý 50 phòng."),
                new RequestOfUser("Quỳnh Anh", "quynhanh@gmail.com", "Tôi muốn quản lý 10 phòng.")
        );
        model.addAttribute("requestOfUsers", requestOfUsers);
        return "listrequest";
    }
}
