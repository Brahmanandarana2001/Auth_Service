package com.bn.security;

import java.util.ArrayList;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.bn.entity.UserEntity;

public class UserPrincipal implements UserDetails{

	private static final long serialVersionUID = -27777790L;
	
	private UserEntity userEntity;
	private String userId;
    public UserPrincipal(UserEntity userEntity) {
    	this.userEntity=userEntity;
    	this.userId=this.userEntity.getUserId();
    }
	
//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//		/*
//	 * Returns the authorities granted to the user. Cannot return <code>null</code>.
//	 * @return the authorities, sorted by natural key (never <code>null</code>)
//	 */
//		 
//		return new ArrayList<>();
//	}
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
      return userEntity.getRoles()
    		  .stream()
    		  .map(role->new SimpleGrantedAuthority(role.getName())).toList();
    }

    

	@Override
	public String getPassword() {
		
		/**
		 * Returns the password used to authenticate the user.
		 * @return the password
		 */
		return this.userEntity.getEncryptedPassword();
	}

	@Override
	public String getUsername() {
		
		/**
		 * Returns the username used to authenticate the user. Cannot return
		 * <code>null</code>.
		 * @return the username (never <code>null</code>)
		 */
		return this.userEntity.getEmail();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}
	
	@Override
	public boolean isAccountNonLocked() {
		return true;
	}
	
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	
	   public UserEntity getUserEntity() {
	        return this.userEntity; // <-- Add this
	    }
}
