package com.bn.entity;

import java.util.Collection;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="authorities")
public class AuthorityEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,length = 20)
	private String name;
	
	@ManyToMany(mappedBy = "authorities")
	private Collection<RoleEntity>roles;
	
	public AuthorityEntity() {}//hibernate does not work with default constructor
	
	public AuthorityEntity(String name) {
		this.name=name;
	}
}
