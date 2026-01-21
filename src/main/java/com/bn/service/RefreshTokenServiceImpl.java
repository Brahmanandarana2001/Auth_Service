package com.bn.service;

import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.bn.entity.RefreshTokenEntity;
import com.bn.entity.UserEntity;
import com.bn.repository.RefreshTokenRepository;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService{
	
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;
	
	@Value("${token.refresh.expiration}")
	private Long refreshTokenDurationTimeInMs;

	@Override
	public RefreshTokenEntity createRefreshToken(UserEntity user) {
		
		//  Remove old refresh token if exists (1 active token per user)
		refreshTokenRepository.deleteByUser(user);
		RefreshTokenEntity refreshToken = new RefreshTokenEntity();
		refreshToken.setUser(user);
		refreshToken.setToken(UUID.randomUUID().toString());
		refreshToken.setExpiryDate(
				new Date(System.currentTimeMillis()+refreshTokenDurationTimeInMs)
				);
		return refreshTokenRepository.save(refreshToken);
		
	}

}
