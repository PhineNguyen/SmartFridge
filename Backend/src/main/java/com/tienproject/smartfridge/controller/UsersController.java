package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.entity.Users;
import com.tienproject.smartfridge.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/users")
@CrossOrigin("*")
public class UsersController {
    private final UserRepository userRepository;

    public UsersController (UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @GetMapping
    public List<Users> getAllUsers(){
        return userRepository.findAll();
    }

    @PostMapping
    public Users addUser(@RequestBody Users user){
        return userRepository.save(user);
    }
}
