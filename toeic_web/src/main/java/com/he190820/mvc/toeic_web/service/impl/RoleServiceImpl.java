package com.he190820.mvc.toeic_web.service.impl;

import com.he190820.mvc.toeic_web.exception.AppException;
import com.he190820.mvc.toeic_web.enums.ErrorCode;
import com.he190820.mvc.toeic_web.model.Role;
import com.he190820.mvc.toeic_web.repository.RoleRepository;
import com.he190820.mvc.toeic_web.service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
    @Override
    public Role findById(long id) {
        return roleRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
    }
}
