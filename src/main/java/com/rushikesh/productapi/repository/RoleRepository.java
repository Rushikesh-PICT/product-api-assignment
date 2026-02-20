package com.rushikesh.productapi.repository;

import com.rushikesh.productapi.entity.user.Role;
import com.rushikesh.productapi.entity.user.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}