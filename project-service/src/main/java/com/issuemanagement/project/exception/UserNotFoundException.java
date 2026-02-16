package com.issuemanagement.project.exception;

/**
 * Exception thrown when a user is not found in the user-service.
 * Used during project creation to validate owner existence.
 */
public class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}
