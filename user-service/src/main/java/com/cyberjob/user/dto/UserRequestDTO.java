package com.cyberjob.user.dto;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String email;
    private String name;
    private String password;
    private String phone;
    private String role;
}