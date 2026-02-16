package com.issuemanagement.issue.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.issuemanagement.issue.DTO.ProjectDTO;

/**
 * Feign client for communicating with Project Service.
 * Enables inter-service calls to verify project existence before creating issues.
 * Uses Spring Cloud load balancer to route requests to the project-service instance.
 */
@FeignClient(name = "project-service")
public interface ProjectServiceClient {

	/**
	 * Retrieve a project by its ID.
	 * Called during validation to ensure the project exists when creating issues.
	 *
	 * @param projectId the ID of the project to retrieve
	 * @return ProjectDTO containing project information
	 * @throws FeignException if project is not found or service is unavailable
	 */
	@GetMapping("/api/projects/{projectId}")
	ProjectDTO getProjectById(@PathVariable("projectId") int projectId);
}