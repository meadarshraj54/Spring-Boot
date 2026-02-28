package com.example.jpaDemo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserSpringBoot createUser(@RequestBody UserSpringBoot user){
        return userService.createUser(user);
    }

    @GetMapping
    public List<UserSpringBoot> getUser(){
        return userService.getAllUser();
    }
}
