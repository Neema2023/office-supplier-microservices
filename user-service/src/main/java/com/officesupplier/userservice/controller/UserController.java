package com.officesupplier.userservice.controller;

import com.officesupplier.userservice.dto.request.LoginRequest;
import com.officesupplier.userservice.dto.request.UserRequest;
import com.officesupplier.userservice.dto.response.ApiResponse;
import com.officesupplier.userservice.dto.response.UserResponse;
import com.officesupplier.userservice.service.UserService;
import com.officesupplier.userservice.util.AppConstants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(AppConstants.API_BASE)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ApiResponse<UserResponse> register(@Valid @RequestBody UserRequest request) {

        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message(AppConstants.USER_REGISTERED)
                .data(userService.register(request))
                .build();
    }

    @PostMapping("/login")
    public ApiResponse<UserResponse> login(@Valid @RequestBody LoginRequest request) {

        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message(AppConstants.USER_LOGIN_SUCCESS)
                .data(userService.login(request))
                .build();
    }

    @GetMapping
    public ApiResponse<List<UserResponse>> getAllUsers() {

        return ApiResponse.<List<UserResponse>>builder()
                .success(true)
                .message(AppConstants.USERS_FETCHED)
                .data(userService.getAllUsers())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUserById(@PathVariable Long id) {

        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message(AppConstants.USER_FETCHED)
                .data(userService.getUserById(id))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequest request) {

        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message(AppConstants.USER_UPDATED)
                .data(userService.updateUser(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return ApiResponse.<String>builder()
                .success(true)
                .message(AppConstants.USER_DELETED)
                .data(null)
                .build();
    }
}