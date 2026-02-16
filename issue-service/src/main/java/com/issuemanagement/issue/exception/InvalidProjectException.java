package com.issuemanagement.issue.exception;

/**
 * Exception thrown when a referenced project does not exist.
 * Thrown during inter-service validation when project ID cannot be verified.
 */
public class InvalidProjectException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InvalidProjectException() {
		super();
	}

	public InvalidProjectException(String message) {
		super(message);
	}

	public InvalidProjectException(String message, Throwable cause) {
		super(message, cause);
	}

	public InvalidProjectException(Throwable cause) {
		super(cause);
	}
}
