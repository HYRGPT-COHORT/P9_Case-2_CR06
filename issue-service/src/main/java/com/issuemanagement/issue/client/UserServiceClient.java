package com.issuemanagement.issue.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.issuemanagement.issue.DTO.UserDetailsDTO;

/**
 * Feign client for communicating with User Service.
 * Enables inter-service calls to verify user existence before creating or updating issues.
 * Uses Spring Cloud load balancer to route requests to the user-service instance.
 */
@FeignClient(name = "user-service")
public interface UserServiceClient {

	/**
	 * Retrieve a user by their ID.
	 * Called during validation to ensure the user (assignee or creator) exists.
	 *
	 * @param userId the ID of the user to retrieve
	 * @return UserDetailsDTO containing user information
	 * @throws FeignException if user is not found or service is unavailable
	 */
	@GetMapping("/api/users/{userId}")
	UserDetailsDTO getUserById(@PathVariable("userId") int userId);
}
