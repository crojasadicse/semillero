package com.semillero.test1.service;

import java.util.List;



import com.semillero.test1.models.UserRols;

public interface IUserRoleService {

    List<UserRols> getRolesByUser(Long userId);

}
