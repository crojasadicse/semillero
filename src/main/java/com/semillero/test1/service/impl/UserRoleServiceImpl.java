package com.semillero.test1.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.semillero.test1.models.UserRols;
import com.semillero.test1.repository.IUserRoleRepository;
import com.semillero.test1.service.IUserRoleService;

@Service
public class UserRoleServiceImpl implements IUserRoleService {


    private final IUserRoleRepository iUserRoleRepository;

    public UserRoleServiceImpl(IUserRoleRepository iUserRoleRepository) {
        this.iUserRoleRepository = iUserRoleRepository;
    }


    @Override
    public List<UserRols> getRolesByUser(Long userId) {
        return iUserRoleRepository.getRolesByUser(userId);
       
    }

}
