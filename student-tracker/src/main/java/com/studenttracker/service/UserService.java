package com.studenttracker.service;

import com.studenttracker.dto.UserDTO;

public interface UserService {
    UserDTO registerUser(UserDTO dto);
    UserDTO getUserById(Long id);
    UserDTO login(String username, String password);
}
