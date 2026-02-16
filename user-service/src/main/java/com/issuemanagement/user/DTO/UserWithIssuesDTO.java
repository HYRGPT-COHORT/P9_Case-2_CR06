package com.issuemanagement.user.DTO;

import java.util.List;

/**
 * DTO to represent a user along with all issues assigned to them.
 * Used when retrieving user details with their assigned issues via inter-service communication.
 */
public class UserWithIssuesDTO {

	private int userId;
	private String userName;
	private String email;
	private String role;
	private List<IssueDTO> assignedIssues;

	// Constructors
	public UserWithIssuesDTO() {
		super();
	}

	public UserWithIssuesDTO(int userId, String userName, String email, String role, List<IssueDTO> assignedIssues) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.email = email;
		this.role = role;
		this.assignedIssues = assignedIssues;
	}

	// Getters and Setters
	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<IssueDTO> getAssignedIssues() {
		return assignedIssues;
	}

	public void setAssignedIssues(List<IssueDTO> assignedIssues) {
		this.assignedIssues = assignedIssues;
	}
}
