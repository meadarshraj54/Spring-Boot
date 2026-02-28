package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    private ResponseEntity<User> createUser(@RequestBody User user){
        User u = userService.createUser(user);
        return new ResponseEntity<>(u, HttpStatus.CREATED);
    }

    @PutMapping
    private ResponseEntity<User> updateUser(@RequestBody User user){
        User u = userService.updateUser(user);

        if(u == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        return ResponseEntity.ok(u);
    }

    @DeleteMapping("{id}")
    private ResponseEntity<String> deleteUser(@PathVariable int id){
        if(!userService.deleteUser(id)){
            ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok("User Deleted");
    }

    @GetMapping
    private List<User> getUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    private ResponseEntity<User> getUser(@PathVariable int id){
        User u = userService.getUserById(id);
        if(u == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(u);
    }

    @GetMapping("/{id}/orders/{orderId}")
    private ResponseEntity<User> getUserOrder(@PathVariable int id, @PathVariable int orderId){
        User u = userService.getUserById(id);
        if(u == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(u);
    }

    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(
            @RequestParam(required = false) String name, @RequestParam(required = false) String email){
        System.out.println(name);
        System.out.println(email);

        List<User> res = userService.searchAllUsers(name, email);

        return ResponseEntity.ok(res);

    }
}
