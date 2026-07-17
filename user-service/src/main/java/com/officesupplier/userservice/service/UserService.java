package com.officesupplier.userservice.service;

import com.officesupplier.userservice.dto.request.LoginRequest;
import com.officesupplier.userservice.dto.request.UserRequest;
import com.officesupplier.userservice.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse register(UserRequest request);

    UserResponse login(LoginRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserRequest request);

    void deleteUser(Long id);

}