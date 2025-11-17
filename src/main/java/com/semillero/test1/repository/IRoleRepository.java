package com.semillero.test1.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.semillero.test1.models.Role;

public interface IRoleRepository extends JpaRepository<Role, Long> {


}
