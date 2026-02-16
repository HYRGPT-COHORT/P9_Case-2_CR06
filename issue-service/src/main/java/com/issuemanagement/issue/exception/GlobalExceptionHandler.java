package com.issuemanagement.issue.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.issuemanagement.issue.DTO.ErrorResponse;

/**
 * Global exception handler for the entire Issue Service application.
 * Provides centralized exception handling and consistent error responses.
 * Converts custom and standard exceptions to appropriate HTTP responses.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Handle IssueNotFoundException.
	 * Triggered when a requested issue cannot be found.
	 *
	 * @param exception the IssueNotFoundException that was thrown
	 * @return ResponseEntity with 404 NOT_FOUND and error details
	 */
	@ExceptionHandler(IssueNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ErrorResponse> handleIssueNotFound(IssueNotFoundException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.NOT_FOUND.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	/**
	 * Handle IssueAlreadyExistsException.
	 * Triggered when attempting to create a duplicate issue.
	 *
	 * @param exception the IssueAlreadyExistsException that was thrown
	 * @return ResponseEntity with 409 CONFLICT and error details
	 */
	@ExceptionHandler(IssueAlreadyExistsException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ResponseEntity<ErrorResponse> handleIssueAlreadyExists(IssueAlreadyExistsException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.CONFLICT.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}

	/**
	 * Handle InvalidProjectException.
	 * Triggered when a referenced project does not exist during inter-service validation.
	 *
	 * @param exception the InvalidProjectException that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and error details
	 */
	@ExceptionHandler(InvalidProjectException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleInvalidProject(InvalidProjectException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle InvalidUserException.
	 * Triggered when a referenced user (assignee or creator) does not exist during inter-service validation.
	 *
	 * @param exception the InvalidUserException that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and error details
	 */
	@ExceptionHandler(InvalidUserException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleInvalidUser(InvalidUserException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle ServiceUnavailableException.
	 * Triggered when an external service (user-service, project-service) is unavailable.
	 *
	 * @param exception the ServiceUnavailableException that was thrown
	 * @return ResponseEntity with 503 SERVICE_UNAVAILABLE and error details
	 */
	@ExceptionHandler(ServiceUnavailableException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public ResponseEntity<ErrorResponse> handleServiceUnavailable(ServiceUnavailableException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.SERVICE_UNAVAILABLE.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
	}

	/**
	 * Handle MethodArgumentNotValidException.
	 * Triggered when @Valid annotation validation fails on request body or parameters.
	 *
	 * @param exception the MethodArgumentNotValidException that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and validation error details
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
		// Extract the first validation error message
		String message = exception.getBindingResult().getAllErrors().stream()
			.map(error -> error.getDefaultMessage())
			.findFirst()
			.orElse("Invalid input provided");

		ErrorResponse error = new ErrorResponse(
			message,
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle HttpMessageNotReadableException.
	 * Triggered when JSON parsing fails (e.g., invalid enum values, missing required fields).
	 *
	 * @param exception the HttpMessageNotReadableException that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and error details
	 */
	@ExceptionHandler(HttpMessageNotReadableException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException exception) {
		String message = "Invalid request body";
		String exceptionMessage = exception.getMessage();
		
		if (exceptionMessage != null) {
			if (exceptionMessage.contains("IssueType")) {
				message = "Invalid issue type. Valid values are: TASK, BUG, FEATURE";
			} else if (exceptionMessage.contains("IssuePriority")) {
				message = "Invalid priority. Valid values are: LOW, MEDIUM, HIGH";
			} else if (exceptionMessage.contains("IssueStatus")) {
				message = "Invalid status. Valid values are: TO_DO, DEVELOPMENT, TESTING, COMPLETED";
			} else if (exceptionMessage.contains("JSON parse error")) {
				message = "Invalid JSON format in request body";
			}
		}
		
		ErrorResponse error = new ErrorResponse(
			message,
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle generic Exceptions.
	 * Catches any unexpected exceptions and returns a 500 INTERNAL_SERVER_ERROR.
	 *
	 * @param exception the generic Exception that was thrown
	 * @return ResponseEntity with 500 INTERNAL_SERVER_ERROR and error details
	 */
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception exception) {
		// Log the exception for debugging
		exception.printStackTrace();
		
		ErrorResponse error = new ErrorResponse(
			"An unexpected error occurred: " + exception.getMessage(),
			HttpStatus.INTERNAL_SERVER_ERROR.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}
