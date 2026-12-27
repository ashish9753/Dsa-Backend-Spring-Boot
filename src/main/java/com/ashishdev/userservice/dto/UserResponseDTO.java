package com.ashishdev.userservice.dto;

import com.ashishdev.userservice.entity.UserEntiry;
import lombok.Data;

@Data
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String profileImage;

}

