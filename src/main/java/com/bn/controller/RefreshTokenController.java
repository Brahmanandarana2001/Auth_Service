package com.bn.controller;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.bn.entity.RefreshTokenEntity;
import com.bn.entity.RoleEntity;
import com.bn.entity.UserEntity;
import com.bn.repository.RefreshTokenRepository;
import com.bn.security.SecurityConstants;
import com.bn.service.RefreshTokenService;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@RestController
@RequestMapping("/auth")
public class RefreshTokenController {
	@Autowired
	private RefreshTokenRepository refreshTokenRepository;
	@Autowired
	private RefreshTokenService refreshTokenService;

	public ResponseEntity<?> refresh(@RequestBody Map<String, String> request){
		String refreshTokenValue = request.get("refreshToken");
		RefreshTokenEntity refreshToken= refreshTokenRepository.findByToken(refreshTokenValue)
		      .orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid refresh token"));
		//revoked
		if(refreshToken.isRevoked()) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token revoked");
		}
		if(refreshToken.getExpiryDate().before(new Date())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh Token Expired");
		}
		UserEntity user = refreshToken.getUser();
		//Generate new Access token
		 List<String> roles = user.getRoles()
		 .stream()
		 .map(r->r.getName().replace("ROLE_", ""))
		 .toList();
		 
		 String newAccessToken = Jwts.builder()
		 .setSubject(user.getUserId())
		 .claim("roles", roles)
		 .setIssuedAt(new Date())
		 .setExpiration(
				 new Date(System.currentTimeMillis()+
						 Long.parseLong(SecurityConstants.getTokenExpirationTime()))
				 ).signWith(
						 Keys.hmacShaKeyFor(SecurityConstants.getTokenSecret().getBytes()),
						 SignatureAlgorithm.HS512
						 )
		 .compact();
		 
		 return ResponseEntity.ok(Map.of(
				 "accessToken",newAccessToken,
				 "expiresIn", Long.parseLong(SecurityConstants.getTokenExpirationTime())/1000
				 ));
	}
}
