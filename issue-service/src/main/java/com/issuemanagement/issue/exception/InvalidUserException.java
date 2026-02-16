package com.issuemanagement.issue.exception;

/**
 * Exception thrown when a referenced user does not exist.
 * Thrown during inter-service validation when user ID (assignee or creator) cannot be verified.
 */
public class InvalidUserException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InvalidUserException() {
		super();
	}

	public InvalidUserException(String message) {
		super(message);
	}

	public InvalidUserException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidUserException(Throwable cause) {
		super(cause);
	}
}
