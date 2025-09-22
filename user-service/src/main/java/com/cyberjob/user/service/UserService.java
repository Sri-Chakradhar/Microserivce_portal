package com.cyberjob.user.service;

import com.cyberjob.user.dto.UserDTO;
import com.cyberjob.user.dto.UserRequestDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserRequestDTO request);
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    void deleteUser(Long id);
}
