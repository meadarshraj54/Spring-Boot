package com.example.jpaDemo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public UserSpringBoot createUser(UserSpringBoot user){
        return userRepo.save(user);
    }

    public List<UserSpringBoot> getAllUser() {
        return userRepo.findAll();
    }
}
