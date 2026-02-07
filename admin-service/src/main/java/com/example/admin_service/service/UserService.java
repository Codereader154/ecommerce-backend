package com.example.admin_service.service;

import com.example.admin_service.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    User registerUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
}