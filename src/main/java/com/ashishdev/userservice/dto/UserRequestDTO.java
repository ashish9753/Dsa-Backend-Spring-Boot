package com.ashishdev.userservice.dto;


import com.ashishdev.userservice.entity.UserEntiry;
import lombok.Data;

@Data
public class UserRequestDTO {
    private Long id;
    private String name;
    private String email;
    private String profileImage;
    private String password;
    private UserEntiry.Role role;
}

