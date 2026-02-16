package com.issuemanagement.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import com.issuemanagement.user.DTO.LoginRequestDTO;
import com.issuemanagement.user.DTO.LoginResponseDTO;
import com.issuemanagement.user.DTO.SignUpRequestDTO;
import com.issuemanagement.user.DTO.SignUpResponseDTO;
import com.issuemanagement.user.DTO.UserDetailsDTO;
import com.issuemanagement.user.service.UserService;
import com.issuemanagement.user.DTO.IssueDTO;
/**
 * REST Controller for user management endpoints.
 * Handles user registration, authentication, and retrieval operations.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	/**
	 * POST /api/users
	 * Register a new user with provided details.
	 *
	 * @param request the sign-up request DTO with validation
	 * @return ResponseEntity with 201 CREATED status and SignUpResponseDTO
	 */
	@PostMapping
	public ResponseEntity<SignUpResponseDTO> signUp(@Valid @RequestBody SignUpRequestDTO request) {
		SignUpResponseDTO response = userService.signUp(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	/**
	 * POST /api/users/login
	 * Authenticate user with email and password.
	 *
	 * @param request the login request DTO with validation
	 * @return ResponseEntity with 200 OK status and LoginResponseDTO
	 */
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
		LoginResponseDTO response = userService.login(request);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}

	/**
	 * GET /api/users
	 * Retrieve a list of all users in the system.
	 *
	 * @return ResponseEntity with 200 OK and list of UserDetailsDTO,
	 *         or 204 NO_CONTENT if no users exist
	 */
	@GetMapping
	public ResponseEntity<List<UserDetailsDTO>> getAllUsers() {
		List<UserDetailsDTO> users = userService.getAllUsers();
		if (users.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(users);
	}

	/**
	 * GET /api/users/{userId}
	 * Retrieve details of a specific user by their ID.
	 *
	 * @param userId the user ID to retrieve
	 * @return ResponseEntity with 200 OK and UserDetailsDTO
	 * @throws UserNotFoundException if user does not exist
	 */
	@GetMapping("/{userId}")
	public ResponseEntity<UserDetailsDTO> getUserById(@PathVariable int userId) {
		UserDetailsDTO user = userService.getUserById(userId);
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

	/**
	 * GET /api/users/{userId}/issues
	 * Retrieve issues assigned to a specific user by user ID.
	 * This is a placeholder for inter-service communication with the issue-service.
	 *
	 * @param userId the user ID for which to retrieve issues
	 * @return ResponseEntity with 200 OK (stub implementation)
	 */
	@GetMapping("/{userId}/issues")
	public ResponseEntity<List<IssueDTO>> getUserIssues(@PathVariable int userId) {
		List<IssueDTO> issues = userService.getIssuesByUserId(userId);
		return ResponseEntity.status(HttpStatus.OK)
			.body(issues);
	}

	/**
	 * GET /api/users/username/{username}/issues
	 * Retrieve issues assigned to a specific user by username.
	 *
	 * @param username the username for which to retrieve issues
	 * @return ResponseEntity with 200 OK and list of IssueDTO
	 * @throws UserNotFoundException if user does not exist
	 * @throws NoIssuesFoundException if no issues are found for the user
	 */
	@GetMapping("/username/{username}/issues")
	public ResponseEntity<List<IssueDTO>> getUserIssuesByUsername(@PathVariable String username) {
		List<IssueDTO> issues = userService.getIssuesByUsername(username);
		return ResponseEntity.status(HttpStatus.OK).body(issues);
	}
}
