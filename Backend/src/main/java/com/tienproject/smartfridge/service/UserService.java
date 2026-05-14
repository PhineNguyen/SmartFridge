package com.tienproject.smartfridge.service;
import com.tienproject.smartfridge.dto.UserResponse;
import com.tienproject.smartfridge.entity.Users;
import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();
    UserResponse saveUser(Users user);
}
