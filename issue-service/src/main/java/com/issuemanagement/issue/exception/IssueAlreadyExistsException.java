package com.issuemanagement.issue.exception;

/**
 * Exception thrown when attempting to create a duplicate issue.
 * Thrown when an issue with the same unique identifier already exists.
 */
public class IssueAlreadyExistsException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public IssueAlreadyExistsException() {
		super();
	}

	public IssueAlreadyExistsException(String message) {
		super(message);
	}

	public IssueAlreadyExistsException(String message, Throwable cause) {
		super(message, cause);
	}

	public IssueAlreadyExistsException(Throwable cause) {
		super(cause);
	}
}
