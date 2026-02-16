package com.issuemanagement.issue.exception;

/**
 * Exception thrown when a requested issue cannot be found.
 * Thrown when trying to retrieve, update, or delete a non-existent issue.
 */
public class IssueNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public IssueNotFoundException() {
		super();
	}

	public IssueNotFoundException(String message) {
		super(message);
	}

	public IssueNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}

	public IssueNotFoundException(Throwable cause) {
		super(cause);
	}
}
