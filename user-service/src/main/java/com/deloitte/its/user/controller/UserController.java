package com.deloitte.its.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.*;

import com.deloitte.its.user.dto.*;

import com.deloitte.its.user.service.UserService;

import jakarta.validation.Valid;

/**
 * REST controller for User Service.
 * It marks a class as a REST API controller and automatically serializes return values to JSON.
 * Handles all HTTP requests related to user registration, login,
 * and retrieving user-related issues (inter-service communication).
 * Base URL: /api/users
 */
@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

    // Injecting the UserService to delegate business logic
    @Autowired
    private UserService userService;

    /**
     * Registers a new user (Project Owner or Assignee).
     * Validates input and saves to user DB.
     * Returns 201 Created on success.
     */
    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody SignUpRequestDTO request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(request));
    }

    /**
     * Authenticates a user by email and password.
     * Returns user role and userId on successful login.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request)
    {
        return ResponseEntity.ok(userService.login(request));
    }

    /**
     * Retrieves a list of all registered users.
     */
    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers()
    {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    /**
     * Retrieves a specific user by their unique userId.
     * Returns 404 if user not found.
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Integer userId)
    {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    /**
     * Retrieves all issues assigned to the user identified by userId.
     * Uses Feign Client to communicate with issue-service (inter-service call).
     */
    @GetMapping("/{userId}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getUserIssues(@PathVariable Integer userId)
    {
        return ResponseEntity.ok(userService.getUserIssues(userId));
    }

    /**
     * Retrieves all issues assigned to a user identified by their name.
     * Uses Feign Client to communicate with issue-service (inter-service call).
     */
    @GetMapping("/name/{name}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByName(@PathVariable String name)
    {
        return ResponseEntity.ok(userService.getIssuesByName(name));
    }
}