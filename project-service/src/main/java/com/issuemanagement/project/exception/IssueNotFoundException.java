package com.issuemanagement.project.exception;

/**
 * Exception thrown when no issues are found for a project.
 */
public class IssueNotFoundException extends Exception {
    public IssueNotFoundException(String message) {
        super(message);
    }
}
