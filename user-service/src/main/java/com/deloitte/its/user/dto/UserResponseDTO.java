package com.deloitte.its.user.dto;

import com.deloitte.its.user.entity.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {

    private Integer userId;
    private String name;
    private String email;
    private String profileimage;
    private UserRole role;
    
    // Password is intentionally excluded
    // This DTO is safe to return to any client

}