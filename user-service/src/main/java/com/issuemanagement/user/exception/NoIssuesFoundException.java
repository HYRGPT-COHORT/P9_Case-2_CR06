package com.issuemanagement.user.exception;

/**
 * Exception thrown when no issues are found for a given user.
 * Thrown when attempting to retrieve issues assigned to a user but the list is empty.
 */
public class NoIssuesFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NoIssuesFoundException() {
		super();
	}

	public NoIssuesFoundException(String message) {
		super(message);
	}

	public NoIssuesFoundException(String message, Throwable cause) {
		super(message, cause);
	}

	public NoIssuesFoundException(Throwable cause) {
		super(cause);
	}
}
