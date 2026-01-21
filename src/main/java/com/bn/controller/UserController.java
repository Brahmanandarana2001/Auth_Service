package com.bn.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bn.dto.UserDto;
import com.bn.dto.UserRequestModel;
import com.bn.dto.UserResponseModel;
import com.bn.service.UserService;
import com.bn.utils.Roles;

@RestController
@RequestMapping("/api")
public class UserController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private ModelMapper mapper;
	
	
	@PostMapping("/create") // Public signup
	public ResponseEntity<UserResponseModel> createUser(
	        @Validated @RequestBody UserRequestModel userRequestModel) {

	    mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
	    UserDto userDto = mapper.map(userRequestModel, UserDto.class);

	    // Always assign ROLE_USER for public signup
	    userDto.setRoles(Set.of(Roles.ROLE_USER.name()));

	    UserDto createdUser = userService.createUser(userDto);

	    UserResponseModel responseModel = mapper.map(createdUser, UserResponseModel.class);
	    return ResponseEntity.status(HttpStatus.CREATED).body(responseModel);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("/admin/create")
	public ResponseEntity<UserResponseModel> createAdminUser(
		@Validated	@RequestBody UserRequestModel adminRequestModel){
		mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
		UserDto userDto = mapper.map(adminRequestModel, UserDto.class);
		userDto.setRoles(Set.of(Roles.ROLE_ADMIN.name()));
		UserDto createdUser = userService.createUser(userDto);
		UserResponseModel responseModel = mapper.map(createdUser, UserResponseModel.class);
		return ResponseEntity.status(HttpStatus.CREATED).body(responseModel);
		
	}
	
	
	@GetMapping("/get/{id}")
	public ResponseEntity<UserResponseModel>getById(@PathVariable Long id)  {
		UserDto userDto = userService.getByUserId(id);
		UserResponseModel responseModel = mapper.map(userDto, UserResponseModel.class);
		return ResponseEntity.status(HttpStatus.OK).body(responseModel);
	}
	@GetMapping(value="/getAll/{userId}")
	public ResponseEntity<UserResponseModel>getUserByUserId(@PathVariable("userId")String userId){
		UserDto userDto = userService.getUserByUserId(userId);
		UserResponseModel responseModel = mapper.map(userDto, UserResponseModel.class);
		return ResponseEntity.status(HttpStatus.OK).body(responseModel);
	}
	@PutMapping(path="/{userId}")
	public ResponseEntity<UserResponseModel>updateUserBuUserId(@PathVariable("userId")String UserId,@RequestBody UserDto userDto){
		try {
		UserDto updateUser = userService.updateUser(userDto, UserId);
		UserResponseModel responseModel = mapper.map(updateUser, UserResponseModel.class);
		return ResponseEntity.status(HttpStatus.OK).body(responseModel);
		}catch(Exception e) {
			return ResponseEntity.notFound().build();
		}
	}
	@DeleteMapping(path="/{userId}")
	public ResponseEntity<Map<String,String>>deleteUser(@PathVariable("userId")String userId){
		userService.deleteUser(userId);
		Map<String, String> response = new HashMap<String,String>();
		response.put("message", "user deleted succesfully");
		return ResponseEntity.ok(response);
		
	}
	
	 
	
}
