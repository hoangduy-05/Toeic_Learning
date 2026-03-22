package com.he190820.mvc.toeic_web.mapper.impl;

import com.he190820.mvc.toeic_web.dto.request.user.UserCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.user.UserResponse;
import com.he190820.mvc.toeic_web.mapper.UserMapper;
import com.he190820.mvc.toeic_web.model.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Component
public class UserMapperImpl implements UserMapper {
    @Override
    public UserResponse toUserResponse(User user) {
        if (user == null) {
            return null;
        }

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setUsername(user.getUsername());
        userResponse.setEmail(user.getEmail());
        userResponse.setCreatedAt(user.getCreatedAt());

        userResponse.setRole(user.getRole());

        return userResponse;
    }

    @Override
    public User toUserEntity(UserCreateRequest request) {
        if (request == null) {
            return null;
        }
        User entity = new User();
        entity.setUsername(request.getUsername());
        entity.setEmail(request.getEmail());
        entity.setPassword(request.getPassword());
        if (request.getCreatedAt() != null) {
            entity.setCreatedAt(request.getCreatedAt());
        } else {
            entity.setCreatedAt(LocalDateTime.now());
        }
        return entity;
    }


}
