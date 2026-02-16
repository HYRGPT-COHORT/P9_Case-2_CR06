package com.issuemanagement.issue.DTO;

/**
 * Simple DTO to capture user details from the response.
 * Minimal representation needed for validation purposes.
 */
public class UserDetailsDTO {
	private int id;
	private String name;
	private String email;

	public UserDetailsDTO() {
	}

	public UserDetailsDTO(int id, String name, String email) {
		this.id = id;
		this.name = name;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
