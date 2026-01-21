package com.bn.security;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.bn.additionalSecu.SpringApplicationContext;
import com.bn.dto.LoginRequestModel;
import com.bn.dto.UserDto;
import com.bn.entity.RefreshTokenEntity;
import com.bn.entity.UserEntity;
import com.bn.service.RefreshTokenService;
import com.bn.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter{

	public AuthenticationFilter(AuthenticationManager authenticationManager) {
		super(authenticationManager);
		//setFilterProcessesUrl("/login");//No required only for understanding register now working
	}

	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
			throws AuthenticationException {
		
		// ONLY handle /login
//	    if (!"/login".equals(request.getServletPath())) {//same in above just for understanding
//	        return null;
//	    }
		
		try {
			LoginRequestModel creds = new ObjectMapper().
					readValue(request.getInputStream(), LoginRequestModel.class);
			return getAuthenticationManager().
					authenticate
					(new UsernamePasswordAuthenticationToken(creds.getEmail(), creds.getPassword(),new ArrayList<>()));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException();
		}
		
	}
//	@Override
//	protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
//			Authentication authResult) throws IOException, ServletException {
//	     String userEmail=((UserPrincipal)authResult.getPrincipal()).getUsername();
//	     UserDto userDto=((UserService)SpringApplicationContext.getBean("userServiceImpl")).getUserDetailsByEmail(userEmail);
//	     String commonKey = SecurityConstants.getTokenSecret();
//	     SecretKey secretKey = Keys.hmacShaKeyFor(commonKey.getBytes());
//	     
//	     // Collect roles
//	    // List<String> roles = userDto.getRoles().stream().map(role->role.getN)
//	     Collection<String> role = userDto.getRoles();//i add this one new
//	     String token=Jwts.builder()
//	     .subject(userDto.getUserId())
//	     .claim("role", role)//i add this one new
//	     .expiration(Date.from(Instant.now().plusMillis
//	    		 (Long.parseLong(SecurityConstants.getTokenExpirationTime()))))
//	     .signWith(secretKey)
//	     .compact();
//	     
//	     response.addHeader(SecurityConstants.HEADER_STING, SecurityConstants.TOKEN_PREFIX+token);
//	     response.addHeader(SecurityConstants.USER_ID, userDto.getUserId());
//	}
	@Override
	protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response,
	                                        FilterChain chain, Authentication authResult)
	        throws IOException {

	    UserPrincipal userPrincipal = (UserPrincipal) authResult.getPrincipal();
	    UserEntity userEntity = userPrincipal.getUserEntity();

	    // Extract role names
	    List<String> roles = userEntity.getRoles()
	            .stream()
	            .map(r -> r.getName().replace("ROLE_", "")) // ADMIN, USER, etc.
	            .toList();

	    String token = Jwts.builder()
	            .setSubject(userEntity.getUserId())
	            .claim("roles", roles) // ✅ store roles as List<String>
	            .setIssuedAt(new Date())
	            .setExpiration(Date.from(Instant.now().plusMillis(Long.parseLong(SecurityConstants.getTokenExpirationTime()))))
	            .signWith(Keys.hmacShaKeyFor(SecurityConstants.getTokenSecret().getBytes()), SignatureAlgorithm.HS512)
	            .compact();
	    
	   // RefreshTokenService refreshTokenService = (RefreshTokenService)SpringApplicationContext.getBean("refreshTokenService");
	    RefreshTokenService refreshTokenService = SpringApplicationContext.getBean(RefreshTokenService.class);
	     RefreshTokenEntity refreshToken = refreshTokenService.createRefreshToken(userEntity);

	    response.addHeader(SecurityConstants.HEADER_STING, SecurityConstants.TOKEN_PREFIX + token);
	    response.addHeader("X-Refresh-Token", refreshToken.getToken());
	    response.addHeader(SecurityConstants.USER_ID, userEntity.getUserId());
	}

}


//package com.bn.security;
//
//import java.io.IOException;
//import java.time.Instant;
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.Date;
//import java.util.List;
//import java.util.stream.Collectors;
//
//import javax.crypto.SecretKey;
//
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//import com.bn.additionalSecu.SpringApplicationContext;
//import com.bn.dto.LoginRequestModel;
//import com.bn.dto.UserDto;
//import com.bn.entity.RoleEntity;
//import com.bn.service.UserService;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter {
//
//    public AuthenticationFilter(AuthenticationManager authenticationManager) {
//        super(authenticationManager);
//    }
//
//    @Override
//    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
//            throws AuthenticationException {
//        try {
//            LoginRequestModel creds = new ObjectMapper()
//                    .readValue(request.getInputStream(), LoginRequestModel.class);
//
//            return getAuthenticationManager().authenticate(
//                    new UsernamePasswordAuthenticationToken(
//                            creds.getEmail(),
//                            creds.getPassword(),
//                            new ArrayList<>()
//                    )
//            );
//        } catch (IOException e) {
//            throw new RuntimeException();
//        }
//    }
//
//    @Override
//    protected void successfulAuthentication(HttpServletRequest request,
//                                            HttpServletResponse response,
//                                            FilterChain chain,
//                                            Authentication authResult)
//            throws IOException, ServletException {
//
//        String userEmail = ((UserPrincipal) authResult.getPrincipal()).getUsername();
//        UserDto userDto = ((UserService) SpringApplicationContext.getBean("userServiceImpl"))
//                .getUserDetailsByEmail(userEmail);
//
//        String commonKey = SecurityConstants.getTokenSecret();
//        SecretKey secretKey = Keys.hmacShaKeyFor(commonKey.getBytes());
//
//        // ✅ Extract clean role names (without ROLE_ prefix if you want to add later in Course Service)
//        @SuppressWarnings("unchecked")
//        List<String> roles = ((Collection<RoleEntity>) userDto.getRoles())
//                .stream()
//                .map(roleEntity -> roleEntity.getName().replace("ROLE_", ""))
//                .collect(Collectors.toList());
//
//
//
//        String token = Jwts.builder()
//                .subject(userDto.getUserId())
//                .claim("role", roles) // clean roles list
//                .expiration(Date.from(Instant.now().plusMillis(
//                        Long.parseLong(SecurityConstants.getTokenExpirationTime()))))
//                .signWith(secretKey)
//                .compact();
//
//        response.addHeader(SecurityConstants.HEADER_STING, SecurityConstants.TOKEN_PREFIX + token);
//        response.addHeader(SecurityConstants.USER_ID, userDto.getUserId());
//    }
//}
//
