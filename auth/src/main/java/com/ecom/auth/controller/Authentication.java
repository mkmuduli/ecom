package com.ecom.auth.controller;

import org.springframework.web.bind.annotation.RestController;

import com.ecom.auth.service.UserService;

import com.ecom.auth.dto.UserDTO;
import com.ecom.auth.entity.User;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/api/v1/auth")
public class Authentication {

    public final UserService userService;

    public Authentication(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/sign-up")
    public User postMethodName(@RequestBody UserDTO user) {
        return userService.createUser(user);
    }

    @GetMapping("/test")
    public String getMethodName(@RequestParam String id) {
        
        User user = userService.getUser(Long.parseLong(id));
        System.out.println(user);
        return "hello";
    }
    
   
    
}
