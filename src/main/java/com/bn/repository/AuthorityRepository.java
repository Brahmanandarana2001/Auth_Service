package com.bn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bn.entity.AuthorityEntity;

public interface AuthorityRepository extends JpaRepository<AuthorityEntity, Long> {
       AuthorityEntity findByName(String name);
}
