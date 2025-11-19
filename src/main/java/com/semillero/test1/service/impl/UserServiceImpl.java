package com.semillero.test1.service.impl;


import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.semillero.test1.models.User;
import com.semillero.test1.repository.IUserRepository;
import com.semillero.test1.repository.IUserRoleRepository;




@Service
public class UserServiceImpl implements  UserDetailsService {


    private final IUserRepository userRepository;
    private final IUserRoleRepository userRoleRepository;

    public UserServiceImpl(IUserRepository userRepository, IUserRoleRepository userRoleRepository) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;

    }



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = userRepository.getByUserName(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        var userRols = userRoleRepository.getRolesByUser(user.getId());

        // Contruyo el UserDetails
        var userDetails = new UserDetailsImpl(user, userRols);
        //return new UserDetailsImpl(user, userRols);
        return userDetails;

    }







}
