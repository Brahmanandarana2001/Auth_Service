package com.bn.security;

import java.io.IOException;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import com.bn.entity.UserEntity;
import com.bn.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthorizationFilter extends BasicAuthenticationFilter{
/*
 * BasicAuthenticationFilter it is a security filter check authentication incoming req
 * BasicAuthenticationFilter
 */
	UserRepository userRepository;
	public AuthorizationFilter(AuthenticationManager authenticationManager,UserRepository userRepository) {
		super(authenticationManager);
		this.userRepository=userRepository;
		/*
		 * Needs an AuthenticationManager (required by parent filter).
		 * Also needs your UserRepository to fetch users from the DB when validating the token
		 */
	}
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		
//		super.doFilterInternal(request, response, chain);
		String authorizationHeader = request.getHeader(SecurityConstants.HEADER_STING);
		//read jwt from req header
		//Gets the Authorization header from the request.
		if(authorizationHeader==null ||
				!authorizationHeader.startsWith(SecurityConstants.TOKEN_PREFIX)) {
			chain.doFilter(request, response);
			return ;
			/*
			 * – Validate the header
			 * if there is no req header or it does not start with Bearer -request continues without Authentication
			 */
		}
			authorizationHeader = authorizationHeader.replace(SecurityConstants.TOKEN_PREFIX, "").trim();
			/*
			 * Step C – Extract the token
			 * Remove Bearer prefix → leaves only the raw token string.
			 */
			UsernamePasswordAuthenticationToken authorization=getAuthentication(authorizationHeader);
			SecurityContextHolder.getContext().setAuthentication(authorization);
			chain.doFilter(request, response);
/*
 * Calls getAuthentication() (your custom method) to decode JWT and get user details.
Sets the authentication in Spring Security Context (thread-local).
Now Spring knows which user is authenticated for this request.
 */
	}
	private UsernamePasswordAuthenticationToken getAuthentication(String token) {
		String commonKey = SecurityConstants.getTokenSecret();
		//Reads your JWT secret key from SecurityConstants → converts it to SecretKey.
		if(commonKey==null) {
			return null;
		}
		SecretKey key = Keys.hmacShaKeyFor(commonKey.getBytes());
		Claims claims=Jwts.parser()
		.verifyWith(key)
		.build()
		.parseSignedClaims(token)
		.getPayload();
		/*
		 * Parse JWT claims
		 * Verifies the signature of the token.
           Extracts the claims (payload) inside the token.
		 */
		String userId = claims.getSubject();
		if(userId!=null) {
			UserEntity userEntity = userRepository.findByUserId(userId);
			UserPrincipal userPrincipal = new UserPrincipal(userEntity);
			return new UsernamePasswordAuthenticationToken(userPrincipal, null,userPrincipal.getAuthorities());
		}
		/*
		 * subject was set when the token was generated in your AuthenticationFilter.
         Usually this is the user’s ID
         Finds the UserEntity in DB using the userId.
         Wraps it in your UserPrinciple (custom UserDetails).
         Returns a Spring Security Authentication object containing:
         principal = logged-in user
         credentials = null (we don’t store password here)
         authorities = user’s roles/permissions
		 */
		return null;
		//If token is invalid → authentication is not set
	}
}







/*
 *
 5. Summary of Flow
Client sends request with header:
Authorization: Bearer <jwt_token>
AuthorizationFilter checks header → extracts token.
Parses JWT using secret key.
Gets userId → loads user from DB.
Creates Authentication object → stores in SecurityContext.
Request continues → controller now sees @AuthenticationPrincipal user.
 */
