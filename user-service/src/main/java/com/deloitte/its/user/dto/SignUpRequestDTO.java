package com.deloitte.its.user.dto;

import com.deloitte.its.user.entity.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequestDTO {
	
	@NotBlank(message = "Name is required")
	@Size(min = 2,max = 50,message = "Name must be between 2 and 50 characters")
	private String name;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Please provide a valid email address")
	private String email;
	
	@NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters long")
    private String password;
    
    @NotNull(message = "Role is required")
    private UserRole role;
    
    private String profileimage;// Optional: profile image URL or path 

}
