package com.officesupplier.userservice.mapper;

import com.officesupplier.userservice.dto.request.UserRequest;
import com.officesupplier.userservice.dto.response.UserResponse;
import com.officesupplier.userservice.entity.Role;
import com.officesupplier.userservice.entity.User;
import org.springframework.stereotype.Component;


@Component
public class UserMapper {


    public User toEntity(UserRequest request) {


        return User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .password(request.getPassword())

                // default role
                .role(
                        request.getRole() == null
                                ? Role.CUSTOMER
                                : request.getRole()
                )

                .enabled(true)
                .build();

    }



    public UserResponse toResponse(User user) {


        return UserResponse.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole().name())
                .build();

    }

}