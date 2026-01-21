package com.bn.service;

import com.bn.entity.RefreshTokenEntity;
import com.bn.entity.UserEntity;

public interface RefreshTokenService {

	public RefreshTokenEntity createRefreshToken(UserEntity user);
}
