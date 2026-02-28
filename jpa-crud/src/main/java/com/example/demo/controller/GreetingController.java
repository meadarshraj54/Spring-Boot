package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @GetMapping()
    public String greet(){
        return "Hello World.";
    }

//    @GetMapping("/users")
//    //@RequestMapping(value = "/users", method = RequestMethod.GET)
//    public User getUsers(){
//        return new User(1,"Adarsh","raj@gamil.com");
//    }

}
