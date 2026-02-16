package com.issuemanagement.user.exception;

/**
 * Exception thrown when invalid input is provided to an operation.
 */
public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
