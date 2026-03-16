package com.deloitte.its.issue.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.deloitte.its.issue.dto.UserResponseDTO;


@FeignClient(name="user-service")
public interface UserFeignClient {
	
	@GetMapping("/api/users/{userId}")
	UserResponseDTO getUserById(@PathVariable Integer userId);

}