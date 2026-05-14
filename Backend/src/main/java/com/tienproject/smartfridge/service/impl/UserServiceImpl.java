package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.dto.UserResponse;
import com.tienproject.smartfridge.entity.Users;
import com.tienproject.smartfridge.repository.UserRepository;
import com.tienproject.smartfridge.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service

public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserResponse> getAllUsers(){
        return userRepository.findAll().stream().map(user -> new UserResponse(user.getUserId(),user.getUsername(), user.getEmail())).collect(Collectors.toList());
    }

    @Override
    public UserResponse saveUser(Users user){
        //1.Kiểm tra dữ liệu trống
        if(user.getEmail()==null||user.getEmail().isEmpty()){
            throw new IllegalArgumentException("Email không được để trống");
        }
        //2. Kiểm tra trùng lặp Email
        if(userRepository.existsByEmail(user.getEmail())){
            throw new IllegalArgumentException("Email đã tồn tại");
        }
        //
        //3. Kiểm tra mật khẩu
        if(user.getPassword() == null || user.getPassword().isBlank()){
            throw new IllegalArgumentException("Mật khẩu không được để trống");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Users savedUser = userRepository.save(user);



        //4. Lưu database
        return new UserResponse(savedUser.getUserId(), savedUser.getUsername(),savedUser.getEmail());
    }

}
