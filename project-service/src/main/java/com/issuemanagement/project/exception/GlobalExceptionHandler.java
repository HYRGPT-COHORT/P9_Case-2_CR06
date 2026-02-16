package com.issuemanagement.project.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.issuemanagement.project.DTO.ErrorResponse;
import feign.FeignException;

/**
 * Global exception handler for the entire Project Service application.
 * Provides centralized exception handling and consistent error responses.
 * Converts custom and standard exceptions to appropriate HTTP responses.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Handle ProjectNotFoundException.
	 * Triggered when a requested project cannot be found.
	 *
	 * @param exception the ProjectNotFoundException that was thrown
	 * @return ResponseEntity with 404 NOT_FOUND and error details
	 */
	@ExceptionHandler(ProjectNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ResponseEntity<ErrorResponse> handleProjectNotFound(ProjectNotFoundException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.NOT_FOUND.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	/**
	 * Handle IssueNotFoundException.
	 * Triggered when no issues are found for a project.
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
	 * Handle ProjectAlreadyExistsException.
	 * Triggered when attempting to create a project that already exists.
	 *
	 * @param exception the ProjectAlreadyExistsException that was thrown
	 * @return ResponseEntity with 409 CONFLICT and error details
	 */
	@ExceptionHandler(ProjectAlreadyExistsException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public ResponseEntity<ErrorResponse> handleProjectAlreadyExists(ProjectAlreadyExistsException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.CONFLICT.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}

	/**
	 * Handle InvalidDateRangeException.
	 * Triggered when end date is before start date.
	 *
	 * @param exception the InvalidDateRangeException that was thrown
	 * @return ResponseEntity with 400 BAD_REQUEST and error details
	 */
	@ExceptionHandler(InvalidDateRangeException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ResponseEntity<ErrorResponse> handleInvalidDateRange(InvalidDateRangeException exception) {
		ErrorResponse error = new ErrorResponse(
			exception.getMessage(),
			HttpStatus.BAD_REQUEST.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	/**
	 * Handle HttpMessageNotReadableException.
	 * Triggered when JSON parsing fails (e.g., missing required fields, invalid format).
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
			if (exceptionMessage.contains("projectOwnerId")) {
				message = "Project owner ID is required and must be a valid integer";
			} else if (exceptionMessage.contains("Cannot map `null`")) {
				message = "Required field is missing or null";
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
	 * Handle MethodArgumentNotValidException.
	 * Triggered when @Valid annotation validation fails on request body or parameters.
	 *
	 * @param exception the MethodArgumentNotValidException that was thrown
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
	 * Handle UserNotFoundException.
	 * Triggered when the specified user (owner) does not exist.
	 *
	 * @param exception the UserNotFoundException that was thrown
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
	 * Handle FeignException.
	 * Triggered when communication with another service fails.
	 *
	 * @param exception the FeignException that was thrown
	 * @return ResponseEntity with appropriate status and error details
	 */
	@ExceptionHandler(FeignException.class)
	@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
	public ResponseEntity<ErrorResponse> handleFeignException(FeignException exception) {
		HttpStatus status = HttpStatus.SERVICE_UNAVAILABLE;
		String message = "Service communication failed";
		
		if (exception.status() == 404) {
			status = HttpStatus.NOT_FOUND;
			message = "User not found";
		}
		
		ErrorResponse error = new ErrorResponse(
			message,
			status.value(),
			System.currentTimeMillis()
		);
		return ResponseEntity.status(status).body(error);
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
