package com.deloitte.its.user.service;

import java.util.List;
import com.deloitte.its.user.dto.*;

public interface UserService {
    
	
    UserResponseDTO registerUser (SignUpRequestDTO signUpRequest);
    AuthResponseDTO login(LoginRequestDTO loginRequest); 
    List<UserResponseDTO> getAllUsers(); 
    UserResponseDTO getUserById(Integer userId);
    List<ProjectResponseDTO> getUserProjects(Integer userId);
    List<IssueResponseDTO> getUserIssues(Integer userId);
    List<IssueResponseDTO> getIssuesByName(String name);

}