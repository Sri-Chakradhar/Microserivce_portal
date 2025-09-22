package com.cyberjob.user.mapper;

import com.cyberjob.user.dto.UserDTO;
import com.cyberjob.user.dto.UserRequestDTO;
import com.cyberjob.user.entity.User;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        dto.setPhone(user.getPhone());
        dto.setActive(user.isActive());
        dto.setRole(user.getRole());
        return dto;
    }

    public static User toEntity(UserRequestDTO dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setName(dto.getName());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setRole(dto.getRole());
        user.setActive(true);
        return user;
    }
}
