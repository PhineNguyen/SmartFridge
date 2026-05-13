package com.tienproject.smartfridge.service;
import com.tienproject.smartfridge.entity.Users;
import java.util.List;

public interface UserService {
    List<Users> getAllUsers();
    Users saveUser(Users user);
}
