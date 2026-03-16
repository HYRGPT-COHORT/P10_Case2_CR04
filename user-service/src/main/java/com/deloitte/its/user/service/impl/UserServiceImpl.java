package com.deloitte.its.user.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.deloitte.its.user.dto.AuthResponseDTO;
import com.deloitte.its.user.dto.IssueResponseDTO;
import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.dto.ProjectResponseDTO;
import com.deloitte.its.user.dto.SignUpRequestDTO;
import com.deloitte.its.user.dto.UserResponseDTO;
import com.deloitte.its.user.entity.User;
import com.deloitte.its.user.exception.InvalidCredentialsException;
import com.deloitte.its.user.exception.UserAlreadyExistsException;
import com.deloitte.its.user.exception.UserNotFoundException;
import com.deloitte.its.user.feign.IssueFeignClient;
import com.deloitte.its.user.repository.UserRepo;
import com.deloitte.its.user.service.UserService;

/**
 * Service implementation for User Service.
 * Contains all business logic for user registration, login,
 * and inter-service communication with issue-service and project-service.
 */
@Service
public class UserServiceImpl implements UserService {

    // Repository for CRUD operations on User entity
    @Autowired
    private UserRepo userRepo;

    // Feign Client for calling issue-service endpoints
    @Autowired
    private IssueFeignClient issueFeignClient;

    // Load-balanced RestTemplate for calling project-service via Eureka service discovery
    @Autowired
    private RestTemplate restTemplate;

    // BCrypt password encoder for secure password hashing
    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Registers a new user after checking for duplicate email.
     * Password is encoded with BCrypt before saving.
     */
    public UserResponseDTO registerUser(SignUpRequestDTO signUpRequest) {

        // Check if a user with the same email already exists
        Optional<User> existingUser = userRepo.findByEmail(signUpRequest.getEmail());
        if(existingUser.isPresent())
        {
            throw new UserAlreadyExistsException("User already exists with email: " + signUpRequest.getEmail());
        }

        // Map DTO fields to entity and encode password
        User user = new User();
        user.setName(signUpRequest.getName());
        user.setEmail(signUpRequest.getEmail());
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        user.setProfileimage(signUpRequest.getProfileimage());
        user.setRole(signUpRequest.getRole());

        User savedUser = userRepo.save(user);

        // Map saved entity back to response DTO (password excluded)
        UserResponseDTO response = new UserResponseDTO();
        response.setUserId(savedUser.getUserId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setProfileimage(savedUser.getProfileimage());
        response.setRole(savedUser.getRole());

        return response;
    }

    /**
     * Authenticates user by verifying email and BCrypt-encoded password.
     * Throws InvalidCredentialsException for wrong password.
     */
    @Override
    public AuthResponseDTO login(LoginRequestDTO loginRequest)
    {
        User user = userRepo.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        // Use BCrypt matches() to compare plain-text input with stored hash
        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword()))
        {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        AuthResponseDTO response = new AuthResponseDTO();
        response.setMessage("Login Successful");
        response.setUserId(user.getUserId());
        response.setRole(user.getRole().name());
        return response;
    }

    /**
     * Retrieves all users from the database and maps them to response DTOs.
     */
    @Override
    public List<UserResponseDTO> getAllUsers()
    {
        List<User> users = userRepo.findAll();
        List<UserResponseDTO> responseList = new ArrayList<>();

        for(User user : users)
        {
            UserResponseDTO dto = new UserResponseDTO();
            dto.setUserId(user.getUserId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setProfileimage(user.getProfileimage());
            dto.setRole(user.getRole());
            responseList.add(dto);
        }
        return responseList;
    }

    /**
     * Retrieves a single user by userId.
     * Throws UserNotFoundException if not found.
     */
    @Override
    public UserResponseDTO getUserById(Integer userId)
    {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        UserResponseDTO dto = new UserResponseDTO();

        dto.setUserId(user.getUserId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setProfileimage(user.getProfileimage());
        dto.setRole(user.getRole());
        return dto;
    }

    /**
     * Retrieves projects owned by the given user.
     * Uses load-balanced RestTemplate to call project-service via Eureka (not Feign).
     */
    @Override
    public List<ProjectResponseDTO> getUserProjects(Integer userId)
    {
        ProjectResponseDTO[] projects = restTemplate.getForObject(
                "http://project-service/api/projects/owner/{ownerId}",
                ProjectResponseDTO[].class,
                userId);
        return projects == null ? List.of() : Arrays.asList(projects);
    }

    /**
     * Retrieves all issues assigned to the user by userId.
     * Uses Feign Client to call issue-service (inter-service communication).
     */
    @Override
    public List<IssueResponseDTO> getUserIssues(Integer userId)
    {
        return issueFeignClient.getIssuesByAssignee(userId);
    }

    /**
     * Retrieves issues assigned to the user identified by their name.
     * Looks up user by name first, then delegates to Feign call on issue-service.
     */
    @Override
    public List<IssueResponseDTO> getIssuesByName(String name) {
        User user = userRepo.findByName(name)
            .orElseThrow(() -> new UserNotFoundException("User not found"));
        return issueFeignClient.getIssuesByAssignee(user.getUserId());
    }

}