package com.bn.utils;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Date;
import java.util.Random;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.bn.security.SecurityConstants;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class Utils {
	private final Random RANDOM=new SecureRandom();
	private final String ALPHABATE="dcohucoe9y6e9s";
	
	public String generateUserId(int length) {
		return generateRandomString(length);
	}

	private String generateRandomString(int length) {
	StringBuilder returnValue=new StringBuilder();
	for(int i=0;i<length;i++) {
		returnValue.append(ALPHABATE.charAt(RANDOM.nextInt(ALPHABATE.length())));
	}
		return returnValue.toString();
	}
	
	public String generateToken(String userId) {
		String commonKey = SecurityConstants.getTokenSecret();
		SecretKey secretKey = Keys.hmacShaKeyFor(commonKey.getBytes());
		return Jwts.builder()
				.subject(userId)
				.expiration(Date.from(Instant.now().plusMillis(Long.parseLong(SecurityConstants.getTokenExpirationTime()))))
				.issuedAt(Date.from(Instant.now()))
				.signWith(secretKey)
				.compact();//build the token
	}
	public static boolean hasTokenExpired(String token) {
		boolean returnValue=false;
		try {
			String commonKey = SecurityConstants.getTokenSecret();
			if(commonKey==null) {
				return true;
			}
			SecretKey key = Keys.hmacShaKeyFor(commonKey.getBytes());
			Claims claims=Jwts.parser()
			.verifyWith(key)
			.build()
			.parseSignedClaims(token)
			.getPayload();
			Date tokenExpirationTime = claims.getExpiration();
			Date todayDate = new Date();
			returnValue=tokenExpirationTime.before(todayDate);
		}catch(ExpiredJwtException ext) {
			returnValue=true;
		}
		return returnValue;
	}
}

/*
You currently generate a token inside the authentication filter’s successfulAuthentication(...). That’s fine for the login flow.
The Utills class gives you a single, reusable place to:
Generate tokens (for other flows too: refresh, password reset links, email verify links, admin-issued tokens).
Validate tokens (used by your authorization filter on every request).
Generate random IDs (unrelated to the filter, but useful app-wide)
*/