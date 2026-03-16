package com.deloitte.its.user.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AuthResponseDTO
{
	private String role;
	private Integer userId;
	private String message;
}
