package com.he190820.mvc.toeic_web.service;

import com.he190820.mvc.toeic_web.dto.request.user.UserCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.user.UserUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.user.UserResponse;
import com.he190820.mvc.toeic_web.model.User;

import java.util.List;

public interface UserService {
    public UserResponse login(String username, String password);
    public UserResponse createUser(UserCreateRequest userCreateRequest);
    public UserResponse deleteUser(Long id);
    public List<UserResponse> findAll();
    UserResponse updateUser(Long id, UserUpdateRequest userUpdateRequest);
    public User getUserById(Long id);
}
