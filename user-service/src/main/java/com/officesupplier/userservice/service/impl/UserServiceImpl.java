package com.officesupplier.userservice.service.impl;

import com.officesupplier.userservice.dto.request.LoginRequest;
import com.officesupplier.userservice.dto.request.UserRequest;
import com.officesupplier.userservice.dto.response.UserResponse;
import com.officesupplier.userservice.entity.User;
import com.officesupplier.userservice.exception.EmailAlreadyExistsException;
import com.officesupplier.userservice.exception.UserNotFoundException;
import com.officesupplier.userservice.mapper.UserMapper;
import com.officesupplier.userservice.repository.UserRepository;
import com.officesupplier.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;

    private final UserMapper userMapper;


    @Override
    public UserResponse register(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists");
        }


        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new RuntimeException("Phone number already exists");
        }


        User user = userMapper.toEntity(request);


        user = userRepository.save(user);


        return userMapper.toResponse(user);
    }



    @Override
    public UserResponse login(LoginRequest request) {


        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UserNotFoundException("Invalid email or password")
                );


        if (!user.getPassword().equals(request.getPassword())) {

            throw new UserNotFoundException("Invalid email or password");

        }


        return userMapper.toResponse(user);
    }



    @Override
    public List<UserResponse> getAllUsers() {


        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();

    }



    @Override
    public UserResponse getUserById(Long id) {


        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found")
                );


        return userMapper.toResponse(user);

    }




    @Override
    public UserResponse updateUser(Long id, UserRequest request) {


        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found")
                );


        user.setFirstName(request.getFirstName());

        user.setLastName(request.getLastName());

        user.setEmail(request.getEmail());

        user.setPhoneNumber(request.getPhoneNumber());

        user.setPassword(request.getPassword());


        // Update role if provided
        if (request.getRole() != null) {

            user.setRole(request.getRole());

        }


        User updatedUser = userRepository.save(user);


        return userMapper.toResponse(updatedUser);

    }




    @Override
    public void deleteUser(Long id) {


        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found")
                );


        userRepository.delete(user);

    }

}