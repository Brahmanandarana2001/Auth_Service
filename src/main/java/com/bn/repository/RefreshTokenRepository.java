package com.bn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bn.entity.RefreshTokenEntity;
import com.bn.entity.UserEntity;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {
	
	Optional<RefreshTokenEntity> findByToken(String token);
	void deleteByUser(UserEntity user);

}
