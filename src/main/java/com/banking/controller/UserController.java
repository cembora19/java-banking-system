package com.banking.controller;

import com.banking.dto.ApiResponse;
import com.banking.dto.CreateUserRequest;
import com.banking.dto.CreateUserResponse;
import com.banking.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateUserResponse>> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        CreateUserResponse response = userService.createUser(request.getName());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        response,
                        "User created"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<String>> getAllUsers() {

        userService.showAllUsers();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        null,
                        "Users printed to console"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> getUserById(
            @PathVariable String id) {

        String user = userService.findUserById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        user,
                        "User fetched"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteUser(
            @PathVariable String id) {

        String result = userService.deleteUser(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        result,
                        "User deleted"));
    }

}