package com.example.exam.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.exam.core.auth.annotation.RequireLogin;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth")
public class LoginController {
    @PostMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/test")
    @RequireLogin
    public String test() {
        return "test";
    }
    
    
}
