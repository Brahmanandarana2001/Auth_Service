package com.bn.entity;

import java.util.Collection;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)   // Avoids recursion issues
@ToString(exclude = {"users", "authorities"})      // Exclude collections that cause loops
@Entity
@Table(name="roles")
public class RoleEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,length = 20)
	private String name;
	
	@ManyToMany(mappedBy = "roles")
	private Collection<UserEntity>users;
	
	@ManyToMany(cascade = {CascadeType.PERSIST},fetch = FetchType.EAGER)
			@JoinTable(name="roles_authorities",
			joinColumns=@JoinColumn(name="roles_id",referencedColumnName = "id"),
			inverseJoinColumns = @JoinColumn(name="authorities_id",referencedColumnName = "id"))
	private Collection<AuthorityEntity>authorities;
	
	//public RoleEntity() {}//hibernate does not work with default constructor

	
	public RoleEntity(String name) {
		super();
		this.name=name;
	}
	
}
