package com.issuemanagement.user.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.issuemanagement.user.DTO.IssueDTO;
import com.issuemanagement.user.DTO.LoginRequestDTO;
import com.issuemanagement.user.DTO.LoginResponseDTO;
import com.issuemanagement.user.DTO.SignUpRequestDTO;
import com.issuemanagement.user.DTO.SignUpResponseDTO;
import com.issuemanagement.user.DTO.UserDetailsDTO;

/**
 * Service interface for user management operations.
 * Defines contract for user-related business logic.
 */
public interface UserService {

	/**
	 * Register a new user with the provided sign-up details.
	 *
	 * @param request the sign-up request containing user details
	 * @return SignUpResponseDTO with confirmation message and user details
	 * @throws UserAlreadyExistsException if email already exists
	 */
	SignUpResponseDTO signUp(SignUpRequestDTO request);

	/**
	 * Authenticate a user with provided credentials.
	 *
	 * @param request the login request with email and password
	 * @return LoginResponseDTO with confirmation message and user details
	 * @throws UserNotFoundException if user does not exist
	 * @throws UnauthorizedAccessException if password is incorrect
	 */
	LoginResponseDTO login(LoginRequestDTO request);

	/**
	 * Retrieve a user by their ID.
	 *
	 * @param userId the user's ID
	 * @return UserDetailsDTO with user information
	 * @throws UserNotFoundException if user does not exist
	 */
	UserDetailsDTO getUserById(int userId);

	/**
	 * Retrieve a user by their email address.
	 *
	 * @param email the user's email
	 * @return UserDetailsDTO with user information
	 * @throws UserNotFoundException if user does not exist
	 */
	UserDetailsDTO getUserByEmail(String email);

	/**
	 * Retrieve all users in the system.
	 *
	 * @return list of all UserDetailsDTOs, or empty list if no users exist
	 */
	List<UserDetailsDTO> getAllUsers();

	/**
	 * Retrieve issues assigned to a specific user by user ID.
	 *
	 * @param userId the user ID to retrieve issues for
	 * @return list of IssueDetailsDTOs assigned to the user
	 * @throws UserNotFoundException if user does not exist
	 */
	List<IssueDTO> getIssuesByUserId(int userId);

	/**
	 * Retrieve issues assigned to a specific user by username.
	 *
	 * @param username the username to retrieve issues for
	 * @return list of IssueDetailsDTOs assigned to the user
	 * @throws UserNotFoundException if user does not exist
	 */
	List<IssueDTO> getIssuesByUsername(String username);
}
