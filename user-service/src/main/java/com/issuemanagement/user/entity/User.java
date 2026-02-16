package com.issuemanagement.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * User entity representing a user in the issue management system.
 * Role can be either OWNER (creates/manages projects) or ASSIGNEE (works on issues).
 */
@Entity
public class User {

	/**
	 * Enum representing user roles in the system.
	 * OWNER - Can create and manage projects
	 * ASSIGNEE - Can be assigned to work on issues
	 */
	public enum UserRole {
		OWNER, ASSIGNEE
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String email;
	
	private String name;
	
	private String password;
	
	@Column(length = 500)
	private String profile; // URL to user's profile image
	
	@Convert(converter = UserRoleConverter.class)
	@Column(nullable = false)
	private UserRole role;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public UserRole getRole() {
		return role;
	}
	
	public void setRole(UserRole role) {
		this.role = role;
	}
	
	public User(int id, String email, String name, String password, String profile, UserRole role) {
		super();
		this.id = id;
		this.email = email;
		this.name = name;
		this.password = password;
		this.profile = profile;
		this.role = role;
	}

	public User() {
        super();
    }
	@Override
	public String toString() {
		return "User [id=" + id + ", email=" + email + ", name=" + name + ", password=" + password + ", profile="
				+ profile + ", role=" + role + "]";
	}
	
	
}
