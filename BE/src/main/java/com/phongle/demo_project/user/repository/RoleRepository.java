package com.phongle.demo_project.user.repository;

import com.phongle.demo_project.user.entity.Role;
import com.phongle.demo_project.user.enums.RoleEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(RoleEnum name);
}
