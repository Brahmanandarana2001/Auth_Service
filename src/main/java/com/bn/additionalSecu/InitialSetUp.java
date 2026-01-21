package com.bn.additionalSecu;

import java.util.Arrays;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.bn.entity.AuthorityEntity;
import com.bn.entity.RoleEntity;
import com.bn.entity.UserEntity;
import com.bn.repository.AuthorityRepository;
import com.bn.repository.RoleRepository;
import com.bn.repository.UserRepository;
import com.bn.utils.Roles;
import com.bn.utils.Utils;


import jakarta.transaction.Transactional;

@Component
public class InitialSetUp {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private AuthorityRepository authorityRepository;
	
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	private RoleRepository roleRepository;
	
	@Autowired
	private Utils util;
	
	@EventListener
	@Transactional
	public void onApplicationEvent(ApplicationReadyEvent applicationReadyEvent) {
		AuthorityEntity readAuthority = createAuthority("READ_AUTHORITY");
		AuthorityEntity writeAuthority = createAuthority("WRITE_AUTHORITY");
	    AuthorityEntity deleteAuthority = createAuthority("DELETE_AUTHORITY");
	    
	    RoleEntity roleUser=createRole(Roles.ROLE_USER.name(), Arrays.asList(readAuthority,writeAuthority));
	    RoleEntity roleLearner = createRole(Roles.ROLE_LEARNER.name(), Arrays.asList(readAuthority));
	    RoleEntity roleInstructor = createRole(Roles.ROLE_INSTRUCTOR.name(), Arrays.asList(readAuthority,writeAuthority));
	    RoleEntity roleAdmin = createRole(Roles.ROLE_ADMIN.name(), Arrays.asList(readAuthority,writeAuthority,deleteAuthority));
	
	    if(roleAdmin==null)return;
	    UserEntity adminUser = new UserEntity();
	    adminUser.setFirstName("brahma");
	    adminUser.setLastName("nanda");
	    adminUser.setEmail("bbapu489@gmail.com");
	    adminUser.setUserId(util.generateUserId(20));
	    adminUser.setEncryptedPassword(bCryptPasswordEncoder.encode("Brahma@8144"));
	    adminUser.setRoles(Arrays.asList(roleAdmin));
	
	    UserEntity alreadyStoredAdminUser = userRepository.findByEmail("bbapu489@gmail.com");
	    if(alreadyStoredAdminUser==null) {
	    	userRepository.save(adminUser);
	    }
	}
	
	@Transactional
	private AuthorityEntity createAuthority(String name) {
		AuthorityEntity authorityEntity = authorityRepository.findByName(name);
		if(authorityEntity==null) {
			authorityEntity=new AuthorityEntity(name);
			authorityRepository.save(authorityEntity);
		}
		return authorityEntity;
	}
	
	private RoleEntity createRole(String name,Collection<AuthorityEntity>authorities) {
		RoleEntity entity = roleRepository.findByName(name);
		if(entity==null) {
			entity=new RoleEntity(name);
			entity.setAuthorities(authorities);
			roleRepository.save(entity);
		}
		return entity;
	}
	
	
}
