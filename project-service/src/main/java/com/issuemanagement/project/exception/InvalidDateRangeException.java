package com.issuemanagement.project.exception;

/**
 * Exception thrown when project dates are invalid.
 * For example, when end date is before start date.
 */
public class InvalidDateRangeException extends Exception {
    public InvalidDateRangeException(String message) {
        super(message);
    }
}
