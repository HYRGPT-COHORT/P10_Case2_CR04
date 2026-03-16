package com.deloitte.its.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
//It stores configuration such as ports, datasource details, and framework settings.
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	//It tells JPA to automatically generate the primary key value.
	private Integer userId;
	
	@Column(nullable = false , unique = true)
	private String email;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	private String password;
	
	@Column(name = "profile_image")
	private String profileimage;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)//it stores string project or assigne
	private UserRole role;

}
