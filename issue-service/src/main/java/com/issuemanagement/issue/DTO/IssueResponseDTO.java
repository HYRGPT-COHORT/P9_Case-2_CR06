package com.issuemanagement.issue.DTO;

/**
 * DTO for wrapping successful issue responses.
 * Used in POST /api/issues endpoint to return created issue with a message.
 */
public class IssueResponseDTO {

	private String message;
	private IssueDetailsDTO issue;

	// Constructors
	public IssueResponseDTO() {
		super();
	}

	public IssueResponseDTO(String message, IssueDetailsDTO issue) {
		super();
		this.message = message;
		this.issue = issue;
	}

	// Getters and Setters
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public IssueDetailsDTO getIssue() {
		return issue;
	}

	public void setIssue(IssueDetailsDTO issue) {
		this.issue = issue;
	}
}
