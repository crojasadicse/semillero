package com.semillero.test1.service.impl;

import java.util.List;

import com.semillero.test1.models.UserRols;
import com.semillero.test1.repository.IUserRoleRepository;
import com.semillero.test1.service.IRoleSevice;

public class RolServiceImpl implements IRoleSevice {

    private final IUserRoleRepository iUserRoleRepository;

    public RolServiceImpl(IUserRoleRepository iUserRoleRepository) {
        this.iUserRoleRepository = iUserRoleRepository;
    }

    @Override
    public List<String> getRolesByUserId(Long userId) {
        List<UserRols> userRoles = iUserRoleRepository.getRolesByUser(userId);
        List<String> roleNames = userRoles.stream().map( userRol -> {
            return userRol.getRole().getName();
        })
        .toList();

        return roleNames;
    }
    
}
