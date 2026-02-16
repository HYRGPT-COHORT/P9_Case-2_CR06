package com.issuemanagement.project.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.issuemanagement.project.DTO.UserDTO;

/**
 * Feign client for communicating with the user-service.
 * Used to validate user existence before project creation.
 */
@FeignClient(name = "user-service")
public interface UserFeign {

    /**
     * Get user details by user ID.
     *
     * @param userId the ID of the user to retrieve
     * @return ResponseEntity containing the user details
     */
    @GetMapping("/api/users/{userId}")
    ResponseEntity<UserDTO> getUserById(@PathVariable("userId") int userId);
}
