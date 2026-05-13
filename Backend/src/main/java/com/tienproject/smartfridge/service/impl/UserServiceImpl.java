package com.tienproject.smartfridge.service.impl;

import com.tienproject.smartfridge.entity.Users;
import com.tienproject.smartfridge.repository.UserRepository;
import com.tienproject.smartfridge.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
@Service

public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<Users> getAllUsers(){
        return userRepository.findAll();
    }

    @Override
    public Users saveUser(Users user){
        //1.Kiếm tra dữ liệu trống
        if(user.getEmail()==null||user.getEmail().isEmpty()){
            throw new RuntimeException("Email không được để trống");
        }
        //2. Kiểm tra trung lặp Email
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("Email đã tồn tại");
        }
        //3. Mã hóa mật khẩu
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        //4. Lưu database
        return userRepository.save(user);
    }

}
