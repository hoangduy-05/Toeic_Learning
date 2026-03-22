package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.dto.request.user.UserCreateRequest;
import com.he190820.mvc.toeic_web.dto.request.user.UserUpdateRequest;
import com.he190820.mvc.toeic_web.dto.response.user.UserResponse;
import com.he190820.mvc.toeic_web.exception.AppException;
import com.he190820.mvc.toeic_web.enums.ErrorCode;
import com.he190820.mvc.toeic_web.mapper.UserMapper;
import com.he190820.mvc.toeic_web.model.Role;
import com.he190820.mvc.toeic_web.model.User;
import com.he190820.mvc.toeic_web.repository.UserRepository;
import com.he190820.mvc.toeic_web.security.paswordencrypt.EncryptPassword;
import com.he190820.mvc.toeic_web.service.RoleService;
import com.he190820.mvc.toeic_web.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RoleService roleService;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper,RoleService roleService) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.roleService = roleService;
    }

    @Override
    public UserResponse login(String username, String password) {
        User user = userRepository.getUserByUsername(username);
        if (user == null) {
            throw new AppException(ErrorCode.INVALID_USERNAME);
        }
        if(!EncryptPassword.checkPassword(password, user.getPassword())) {
            throw new AppException(ErrorCode.INVALID_PASSWORD);
        }

        return userMapper.toUserResponse(user);
    }


    @Override
    public UserResponse createUser(UserCreateRequest request) {
        try {
            User user = userMapper.toUserEntity(request);
            user.setPassword(EncryptPassword.encryptPassword(request.getPassword()));
            Role userRole = roleService.findById(request.getRoleid());
            user.setRole(userRole);
            User savedUser = userRepository.save(user);
            return userMapper.toUserResponse(savedUser);
        } catch (Exception e) {
            e.printStackTrace();
            throw new AppException(ErrorCode.CREATE_USER_FAILED);
        }
    }

    @Override
    public UserResponse deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        UserResponse us = userMapper.toUserResponse(user);
        userRepository.deleteById(id);
        return us;
    }

    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(userMapper::toUserResponse).collect(Collectors.toList());
    }

    @Override
    public UserResponse updateUser(Long id, UserUpdateRequest userUpdateRequest) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        u.setEmail(userUpdateRequest.getEmail());
        u.setPassword(EncryptPassword.encryptPassword(userUpdateRequest.getPassword()));
        Role userRole = roleService.findById(userUpdateRequest.getRoleid());
        u.setRole(userRole);
        userRepository.save(u);
        return userMapper.toUserResponse(u);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
    }
}