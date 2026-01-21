package com.bn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bn.entity.RoleEntity;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    RoleEntity findByName(String roleName);
}
