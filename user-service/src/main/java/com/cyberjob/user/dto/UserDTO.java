package com.cyberjob.user.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String email;
    private String name;
    private String phone;
    private boolean active;
    private String role;
}
