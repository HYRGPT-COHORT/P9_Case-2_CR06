package com.issuemanagement.user.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.issuemanagement.user.DTO.ErrorResponse;

/**
 * Global exception handler for the entire application.
 * Provides centralized exception handling and consistent error responses.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Handle UserAlreadyExistsException.
	 * Triggered when attempting to create a user with an existing email.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 409 CONFLICT and error details
	 */
	@ExceptionHandler(UserAlreadyExistsException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ResponseEntity<ErrorResponse> handleUserAlreadyExists(UserAlreadyExistsException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.CONFLICT.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}

	/**
	 * Handle UserNotFoundException.
	 * Triggered when a requested user cannot be found.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 404 NOT_FOUND and error details
	 */
	@ExceptionHandler(UserNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ErrorResponse> handleUserNotFound(UserNotFoundException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.NOT_FOUND.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	/**
	 * Handle UnauthorizedAccessException.
	 * Triggered when user provides invalid credentials during login.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 401 UNAUTHORIZED and error details
	 */
	@ExceptionHandler(UnauthorizedAccessException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ResponseEntity<ErrorResponse> handleUnauthorizedAccess(UnauthorizedAccessException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.UNAUTHORIZED.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
	}

	/**
	 * Handle InvalidInputException.
	 * Triggered when invalid input is provided to an operation.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and error details
	 */
	@ExceptionHandler(InvalidInputException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleInvalidInput(InvalidInputException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle NoIssuesFoundException.
	 * Triggered when no issues are found for a given user.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 404 NOT_FOUND and error details
	 */
	@ExceptionHandler(NoIssuesFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ErrorResponse> handleNoIssuesFound(NoIssuesFoundException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.NOT_FOUND.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	/**
	 * Handle MethodArgumentNotValidException.
	 * Triggered when @Valid annotation validation fails on request body.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and validation error details
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
		String message = exception.getBindingResult().getAllErrors().stream()
			.map(error -> error.getDefaultMessage())
			.findFirst()
			.orElse("Validation failed");

		ErrorResponse error = new ErrorResponse(
			message,
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle generic Exception.
	 * Fallback handler for unexpected exceptions.
	 *
	 * @param exception the exception that was thrown
	 * @return ResponseEntity with 500 INTERNAL_SERVER_ERROR and error details
	 */
	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception exception) {
		ErrorResponse error = new ErrorResponse(
			"An unexpected error occurred: " + exception.getMessage(),
			HttpStatus.INTERNAL_SERVER_ERROR.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
}
