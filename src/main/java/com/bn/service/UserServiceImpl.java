package com.bn.service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.bn.dto.UserDto;
import com.bn.entity.RoleEntity;
import com.bn.entity.UserEntity;
import com.bn.exception.ResourceNotFoundException;
import com.bn.exception.UserNotFoundException;
import com.bn.repository.RoleRepository;
import com.bn.repository.UserRepository;
import com.bn.security.UserPrincipal;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	private RoleRepository roleRepository;


	
	@Override
	public UserDto createUser(UserDto userDto) {
	    userDto.setUserId(UUID.randomUUID().toString());
	    userDto.setEncryptedPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));

	    mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
	    UserEntity userEntity = mapper.map(userDto, UserEntity.class);

	    // Convert role names into RoleEntity from DB
	    Set<RoleEntity> rolesEntity = new HashSet<>();
	    for (String roleName : userDto.getRoles()) {
	        RoleEntity roleEntity = roleRepository.findByName(roleName);
	        if (roleEntity != null) {
	            rolesEntity.add(roleEntity);
	        } else {
	            throw new RuntimeException("Role not found: " + roleName);
	        }
	    }
	    userEntity.setRoles(rolesEntity);

	    userRepo.save(userEntity);

	    return mapper.map(userEntity, UserDto.class);
	}

	
	
	@Override
	public UserDto getByUserId(Long id)  {
		UserEntity entity = userRepo.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("invalid id:"+id));
		UserDto userDto = mapper.map(entity, UserDto.class);
		return userDto;
	}

//	@Override
//	public UserDto getUserByUserId(String id) {
//		UserEntity userEntity = userRepo.findByUserId(id);
//		UserDto userDto = mapper.map(userEntity, UserDto.class);
//		return userDto;
//	}
	@Override
	public UserDto getUserByUserId(String id) {
		UserEntity userEntity = userRepo.findByUserId(id);
		if(userEntity==null) {
			throw new UserNotFoundException("User Not Found:"+id);
			//throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + id);
			
		}
		return mapper.map(userEntity, UserDto.class);
	}

	@Override
	public UserDto getUserDetailsByEmail(String email) {
		UserEntity userEntity = userRepo.findByEmail(email);
		if(userEntity==null) {
			throw new UsernameNotFoundException("email id not found");
		}
		UserDto userDto = mapper.map(userEntity, UserDto.class);
		return userDto;
	}

	@Override
	public UserDto updateUser(UserDto entity, String userId) {
		UserEntity userEntity = userRepo.findByUserId(userId);
		if(userEntity==null) {
			throw new UsernameNotFoundException("user are not found");
		}
		userEntity.setFirstName(entity.getFirstName());
		userEntity.setLastName(entity.getLastName());
		userEntity.setEmail(entity.getEmail());
//		userEntity.setEncryptedPassword(entity.getPassword());
		userEntity.setEncryptedPassword(
				bCryptPasswordEncoder.encode(entity.getPassword()));
		userRepo.save(userEntity);
		UserDto userDto = mapper.map(userEntity,UserDto.class);
		return userDto;
	}

	@Override
	public void deleteUser(String userId) {
		UserEntity entity = userRepo.findByUserId(userId);
		if(entity==null) {
			throw new UsernameNotFoundException("user is not found with user Id:"+userId);
		}
		userRepo.delete(entity);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity entity = userRepo.findByEmail(username);
		if(entity==null) {
			throw new UsernameNotFoundException("email id not found");
		}
		return new UserPrincipal(entity);
	}

}




//package com.bn.service;
//
//import java.util.HashSet;
//import java.util.Set;
//import java.util.UUID;
//import java.util.stream.Collectors;
//
//import org.modelmapper.ModelMapper;
//import org.modelmapper.convention.MatchingStrategies;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.bn.dto.UserDto;
//import com.bn.entity.RoleEntity;
//import com.bn.entity.UserEntity;
//import com.bn.exception.ResourceNotFoundException;
//import com.bn.repository.RoleRepository;
//import com.bn.repository.UserRepository;
//import com.bn.security.UserPrincipal;
//
//@Service
//public class UserServiceImpl implements UserService {
//
//    @Autowired
//    private UserRepository userRepo;
//
//    @Autowired
//    private ModelMapper mapper;
//
//    @Autowired
//    private BCryptPasswordEncoder bCryptPasswordEncoder;
//
//    @Autowired
//    private RoleRepository roleRepository;
//
//    @Override
//    public UserDto createUser(UserDto userDto) {
//        // Generate unique userId
//        userDto.setUserId(UUID.randomUUID().toString());
//
//        // Map DTO to entity
//        mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
//        UserEntity userEntity = mapper.map(userDto, UserEntity.class);
//
//        // Encrypt password
//        userEntity.setEncryptedPassword(bCryptPasswordEncoder.encode(userDto.getPassword()));
//
//        // Map roles from strings to RoleEntity
//        Set<RoleEntity> rolesEntity = new HashSet<>();
//        for (String roleName : userDto.getRoles()) {
//            RoleEntity roleEntity = roleRepository.findByName(roleName);
//            if (roleEntity != null) {
//                rolesEntity.add(roleEntity);
//            } else {
//                throw new RuntimeException("Role not found: " + roleName);
//            }
//        }
//        userEntity.setRoles(rolesEntity);
//
//        // Save entity
//        userRepo.save(userEntity);
//
//        // Map entity back to DTO
//        UserDto dto = mapper.map(userEntity, UserDto.class);
//        dto.setRoles(userEntity.getRoles().stream().map(RoleEntity::getName).collect(Collectors.toSet()));
//        dto.setPassword(null); // do not return password
//        return dto;
//    }
//
//    @Override
//    public UserDto getByUserId(Long id) {
//        UserEntity entity = userRepo.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));
//
//        UserDto dto = mapper.map(entity, UserDto.class);
//        dto.setRoles(entity.getRoles().stream().map(RoleEntity::getName).collect(Collectors.toSet()));
//        return dto;
//    }
//
//    @Override
//    public UserDto getUserByUserId(String userId) {
//        UserEntity userEntity = userRepo.findByUserId(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found with userId: " + userId));
//
//        UserDto dto = mapper.map(userEntity, UserDto.class);
//        dto.setRoles(userEntity.getRoles().stream().map(RoleEntity::getName).collect(Collectors.toSet()));
//        return dto;
//    }
//
//    @Override
//    public UserDto getUserDetailsByEmail(String email) {
//        UserEntity entity = userRepo.findByEmail(email)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
//
//        UserDto dto = mapper.map(entity, UserDto.class);
//        dto.setRoles(entity.getRoles().stream().map(RoleEntity::getName).collect(Collectors.toSet()));
//        return dto;
//    }
//
//    @Override
//    public UserDto updateUser(UserDto dto, String userId) {
//        UserEntity userEntity = userRepo.findByUserId(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found with userId: " + userId));
//
//        userEntity.setFirstName(dto.getFirstName());
//        userEntity.setLastName(dto.getLastName());
//        userEntity.setEmail(dto.getEmail());
//
//        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
//            userEntity.setEncryptedPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
//        }
//
//        userRepo.save(userEntity);
//
//        UserDto updatedDto = mapper.map(userEntity, UserDto.class);
//        updatedDto.setRoles(userEntity.getRoles().stream().map(RoleEntity::getName).collect(Collectors.toSet()));
//        updatedDto.setPassword(null);
//        return updatedDto;
//    }
//
//    @Override
//    public void deleteUser(String userId) {
//        UserEntity entity = userRepo.findByUserId(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("User not found with userId: " + userId));
//        userRepo.delete(entity);
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        UserEntity entity = userRepo.findByEmail(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
//        return new UserPrincipal(entity);
//    }
//}
