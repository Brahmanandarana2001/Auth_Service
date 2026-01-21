package com.bn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bn.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
public UserEntity findByUserId(String userId);
public UserEntity findByEmail(String email);
}


//package com.bn.repository;
//
//import java.util.Optional;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import com.bn.entity.UserEntity;
//
//@Repository
//public interface UserRepository extends JpaRepository<UserEntity, Long> {
//
//    Optional<UserEntity> findByUserId(String userId);
//
//    Optional<UserEntity> findByEmail(String email);
//
//    void deleteByUserId(String userId);
//}
