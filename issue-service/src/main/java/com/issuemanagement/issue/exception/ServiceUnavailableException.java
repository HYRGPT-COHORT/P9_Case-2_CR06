package com.issuemanagement.issue.exception;

/**
 * Thrown when an external service (user-service, project-service) is unavailable.
 * Indicates a temporary failure due to service discovery issues or connectivity problems.
 */
public class ServiceUnavailableException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ServiceUnavailableException(String message) {
		super(message);
	}

	public ServiceUnavailableException(String message, Throwable cause) {
		super(message, cause);
	}
}
