package com.example.demo.services;

import com.example.demo.entity.User;
import com.example.demo.exceptions.UserNotFoundException;
import com.example.demo.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {
    private UserRepository userRepository;
    private final Logger log = LoggerFactory.getLogger(UserService.class);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        log.warn("WARN User Created");
        return userRepository.save(user);
    }

    public User updateUser(User user) {
        User found = userRepository.findById(user.getId())
                .orElseThrow(() -> new UserNotFoundException("User with id " + user.getId() + " don't exits."));
        found.setName(user.getName());
        found.setEmail(user.getEmail());
        return userRepository.save(found);
    }

    public boolean deleteUser(int id) {
        if(!userRepository.existsById(id))
            throw new UserNotFoundException("User with id " + id + " don't exits.");
        userRepository.deleteById(id);
        return true;
    }

    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        if(users.isEmpty())
            throw new NullPointerException("No Users in Database.");
        return users;
    }

    public User getUserById(int id) {
        return userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException("User with id : " + id + " not found.")
                );
    }

    public List<User> searchAllUsers(String name, String email) {
        return userRepository.findByNameIgnoreCaseAndEmailIgnoreCase(name,email);
    }
}
