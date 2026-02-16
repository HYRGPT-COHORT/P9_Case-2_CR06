package com.issuemanagement.user.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.issuemanagement.user.DTO.IssueDTO;
import com.issuemanagement.user.DTO.LoginRequestDTO;
import com.issuemanagement.user.DTO.LoginResponseDTO;
import com.issuemanagement.user.DTO.SignUpRequestDTO;
import com.issuemanagement.user.DTO.SignUpResponseDTO;
import com.issuemanagement.user.DTO.UserDetailsDTO;
import com.issuemanagement.user.entity.User;
import com.issuemanagement.user.exception.UnauthorizedAccessException;
import com.issuemanagement.user.exception.UserAlreadyExistsException;
import com.issuemanagement.user.exception.UserNotFoundException;
import com.issuemanagement.user.exception.NoIssuesFoundException;
import com.issuemanagement.user.feign.IssueFeign;
import com.issuemanagement.user.repository.UserRepository;

/**
 * Implementation of UserService interface.
 * Handles business logic for user management operations.
 */
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private IssueFeign issueFeign;

	/**
	 * Register a new user with provided sign-up details.
	 * Validates email uniqueness before creating new user.
	 *
	 * @param request the sign-up request with user details
	 * @return SignUpResponseDTO containing success message and user details
	 * @throws UserAlreadyExistsException if email is already registered
	 */
	@Override
	public SignUpResponseDTO signUp(SignUpRequestDTO request) {
		// Check if user already exists
		if (userRepository.findByEmail(request.getEmail()).isPresent()) {
			throw new UserAlreadyExistsException("User with email " + request.getEmail() + " already exists");
		}
		User user = modelMapper.map(request, User.class);
//		// Map DTO to entity
//		User user = new User();
//		user.setEmail(request.getEmail());
//		user.setName(request.getName());
//		user.setPassword(request.getPassword());
//		user.setProfile(request.getProfileImage());
//		user.setRole(request.getRole());

		// Save user to database
		User savedUser = userRepository.save(user);

		// Map entity back to DTO and return response
		UserDetailsDTO userDetails = modelMapper.map(savedUser, UserDetailsDTO.class);
		return new SignUpResponseDTO("Your account is created successfully", userDetails);
	}

	/**
	 * Authenticate user with email and password.
	 * Verifies credentials against stored user data.
	 *
	 * @param request the login request with email and password
	 * @return LoginResponseDTO containing success message and user details
	 * @throws UserNotFoundException if user with given email does not exist
	 * @throws UnauthorizedAccessException if password is incorrect
	 */
	@Override
	public LoginResponseDTO login(LoginRequestDTO request) {
		// Find user by email
		User user = userRepository.findByEmail(request.getEmail())
			.orElseThrow(() -> new UserNotFoundException("User with email " + request.getEmail() + " not found"));

		// Validate password (plaintext comparison for demo purposes)
		if (!user.getPassword().equals(request.getPassword())) {
			throw new UnauthorizedAccessException("Invalid password");
		}

		// Map entity to DTO and return response
		UserDetailsDTO userDetails = modelMapper.map(user, UserDetailsDTO.class);
		return new LoginResponseDTO("Login successful", userDetails);
	}

	/**
	 * Retrieve user by their ID.
	 *
	 * @param userId the user's ID
	 * @return UserDetailsDTO with user information
	 * @throws UserNotFoundException if user does not exist
	 */
	@Override
	public UserDetailsDTO getUserById(int userId) {
		User user = userRepository.findById(userId)
			.orElseThrow(() -> new UserNotFoundException("User with ID " + userId + " not found"));

		return modelMapper.map(user, UserDetailsDTO.class);
	}

	/**
	 * Retrieve user by their email address.
	 *
	 * @param email the user's email
	 * @return UserDetailsDTO with user information
	 * @throws UserNotFoundException if user does not exist
	 */
	@Override
	public UserDetailsDTO getUserByEmail(String email) {
		User user = userRepository.findByEmail(email)
			.orElseThrow(() -> new UserNotFoundException("User with email " + email + " not found"));

		return modelMapper.map(user, UserDetailsDTO.class);
	}

	/**
	 * Retrieve all users in the system.
	 *
	 * @return list of all UserDetailsDTOs, or empty list if no users exist
	 */
	@Override
	public List<UserDetailsDTO> getAllUsers() {
		return userRepository.findAll().stream()
			.map(user -> modelMapper.map(user, UserDetailsDTO.class))
			.collect(Collectors.toList());
	}
	
	/**
	 * Retrieve issues assigned to a specific user by user ID.
	 *
	 * @param userId the user ID to retrieve issues for
	 * @return list of IssueDetailsDTOs assigned to the user
	 * @throws UserNotFoundException if user does not exist
	 * @throws NoIssuesFoundException if no issues are found for the user
	 */
	@Override
	public List<IssueDTO> getIssuesByUserId(int userId) {
		// Verify user exists
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User with ID " + userId + " not found"));

		// Call issue-service via Feign client to get issues for the user
		ResponseEntity<List<IssueDTO>> response = issueFeign.getIssuesByAssignee(userId);
		List<IssueDTO> issues = response.getBody();
		
		// Check if issues list is empty or null
		if (issues == null || issues.isEmpty()) {
			throw new NoIssuesFoundException("No issues found assigned to user with ID " + userId);
		}
		
		return issues;
	}

	/**
	 * Retrieve issues assigned to a specific user by username.
	 *
	 * @param username the username to retrieve issues for
	 * @return list of IssueDetailsDTOs assigned to the user
	 * @throws UserNotFoundException if user does not exist
	 * @throws NoIssuesFoundException if no issues are found for the user
	 */
	@Override
	public List<IssueDTO> getIssuesByUsername(String username) {
		// Verify user exists and get user details
		User user = userRepository.findByName(username)
				.orElseThrow(() -> new UserNotFoundException("User with name '" + username + "' not found"));

		// Call issue-service via Feign client to get issues for the user
		ResponseEntity<List<IssueDTO>> response = issueFeign.getIssuesByAssignee(user.getId());
		List<IssueDTO> issues = response.getBody();
		
		// Check if issues list is empty or null
		if (issues == null || issues.isEmpty()) {
			throw new NoIssuesFoundException("No issues found assigned to user '" + username + "'");
		}
		
		return issues;
	}
}
