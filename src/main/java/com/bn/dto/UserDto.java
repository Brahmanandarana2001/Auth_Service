package com.bn.dto;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import com.bn.entity.RoleEntity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
	
private String userId;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private String password;
	
	private String encryptedPassword;
	
	private Collection<String> roles = new HashSet<>();

	
	
}



//package com.bn.dto;
//
//import java.util.HashSet;
//import java.util.Set;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class UserDto {
//
//    private String userId;
//
//    private String firstName;
//
//    private String lastName;
//
//    private String email;
//
//    private String password; // plain password for registration/login
//
//    private Set<String> roles = new HashSet<>(); // e.g., ROLE_USER, ROLE_ADMIN
//}

