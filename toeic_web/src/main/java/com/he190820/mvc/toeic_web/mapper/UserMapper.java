package com.he190820.mvc.toeic_web.mapper;

import com.he190820.mvc.toeic_web.dto.request.user.UserCreateRequest;
import com.he190820.mvc.toeic_web.dto.response.user.UserResponse;
import com.he190820.mvc.toeic_web.model.User;

public interface UserMapper {
    public UserResponse toUserResponse(User user);
    public User toUserEntity(UserCreateRequest user);
}
