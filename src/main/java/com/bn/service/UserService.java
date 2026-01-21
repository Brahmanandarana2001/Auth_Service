package com.bn.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.bn.dto.UserDto;
import com.bn.entity.UserEntity;
import com.bn.exception.ResourceNotFoundException;
import com.bn.exception.ResourceNotFoundException;

public interface UserService extends UserDetailsService{
	/*
	 * Locates the user based on the username. In the actual implementation, the search
	 * may possibly be case sensitive, or case insensitive depending on how the
	 */
public UserDto createUser(UserDto userDto);
public UserDto getByUserId(Long id) ;//throws ResourceNotFoundException;
public UserDto getUserByUserId(String userId);
public UserDto getUserDetailsByEmail(String email);
public UserDto updateUser(UserDto entity,String userId);
public void deleteUser(String userId);
}



//package com.bn.service;
//
//import org.springframework.security.core.userdetails.UserDetailsService;
//
//import com.bn.dto.UserDto;
//
//public interface UserService extends UserDetailsService {
//
//    // Create a new user
//    UserDto createUser(UserDto userDto);
//
//    // Get user by database ID
//    UserDto getByUserId(Long id);
//
//    // Get user by userId (custom unique string)
//    UserDto getUserByUserId(String userId);
//
//    // Get user details by email (for authentication)
//    UserDto getUserDetailsByEmail(String email);
//
//    // Update user information
//    UserDto updateUser(UserDto userDto, String userId);
//
//    // Delete user by userId
//    void deleteUser(String userId);
//}
//
