package com.example.demo.service;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.User;
import java.util.List;

public interface UserService {
    User createUser(UserDTO userDTO);
    User getUserById(Long id);
    User getUserByUsername(String username);
    List<User> getAllUsers();
    void deleteUser(Long id);
}
