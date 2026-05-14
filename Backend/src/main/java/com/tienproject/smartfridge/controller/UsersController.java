package com.tienproject.smartfridge.controller;

import com.tienproject.smartfridge.dto.UserResponse;
import com.tienproject.smartfridge.entity.Users;
import com.tienproject.smartfridge.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("api/users")
@CrossOrigin("*")
public class UsersController {
    private final UserService userService;
    public UsersController (UserService userService){
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        List<UserResponse> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping
    public ResponseEntity<UserResponse> addUser(@Valid @RequestBody Users user){
        UserResponse savedUser = userService.saveUser(user);
        return ResponseEntity.status(201).body(savedUser);
    }
}
