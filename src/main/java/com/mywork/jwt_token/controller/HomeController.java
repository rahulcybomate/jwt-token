package com.mywork.jwt_token.controller;

import com.mywork.jwt_token.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {

    @GetMapping("/user")
    public String getUser() {
        return "hello user";
    }

    @GetMapping("/admin")
    public String getAdmin() {
        return "hello admin";
    }
}

