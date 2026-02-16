package com.issuemanagement.issue.service;

import java.util.List;
import com.issuemanagement.issue.DTO.CreateIssueDTO;
import com.issuemanagement.issue.DTO.IssueDetailsDTO;
import com.issuemanagement.issue.DTO.UpdateIssueDTO;

/**
 * Service interface for issue management operations.
 * Defines the contract for issue creation, retrieval, update, and deletion.
 * Implementations handle business logic and inter-service communication.
 */
public interface IssueService {

	/**
	 * Create a new issue with the provided details.
	 * Validates that the project and referenced users exist via inter-service calls.
	 *
	 * @param createIssueDTO the DTO containing issue details to create
	 * @return IssueDetailsDTO with the created issue information
	 * @throws InvalidProjectException if the project does not exist
	 * @throws InvalidUserException if the assignee or creator does not exist
	 */
	IssueDetailsDTO createIssue(CreateIssueDTO createIssueDTO);

	/**
	 * Retrieve an issue by its ID.
	 *
	 * @param id the ID of the issue to retrieve
	 * @return IssueDetailsDTO with the issue information
	 * @throws IssueNotFoundException if the issue does not exist
	 */
	IssueDetailsDTO getIssueById(int id);

	/**
	 * Retrieve all issues in the system.
	 *
	 * @return List of IssueDetailsDTO containing all issues
	 */
	List<IssueDetailsDTO> getAllIssues();

	/**
	 * Update an existing issue with the provided details.
	 * Only provided fields are updated; others retain their current values.
	 *
	 * @param id the ID of the issue to update
	 * @param updateIssueDTO the DTO containing fields to update
	 * @return IssueDetailsDTO with the updated issue information
	 * @throws IssueNotFoundException if the issue does not exist
	 * @throws InvalidUserException if the new assignee does not exist
	 */
	IssueDetailsDTO updateIssue(int id, UpdateIssueDTO updateIssueDTO);

	/**
	 * Delete an issue by its ID.
	 *
	 * @param id the ID of the issue to delete
	 * @throws IssueNotFoundException if the issue does not exist
	 */
	void deleteIssue(int id);

	/**
	 * Retrieve all issues belonging to a specific project.
	 * Validates that the project exists via inter-service call.
	 *
	 * @param projectId the ID of the project
	 * @return List of IssueDetailsDTO for issues in the project
	 * @throws InvalidProjectException if the project does not exist
	 */
	List<IssueDetailsDTO> getIssuesByProjectId(int projectId);

	/**
	 * Retrieve all issues created by a specific user.
	 * Validates that the user exists via inter-service call.
	 *
	 * @param ownerId the ID of the user who created the issues
	 * @return List of IssueDetailsDTO for issues created by the user
	 * @throws InvalidUserException if the user does not exist
	 */
	List<IssueDetailsDTO> getIssuesByOwnerId(int ownerId);

	/**
	 * Retrieve all issues assigned to a specific user.
	 * Validates that the user exists via inter-service call.
	 *
	 * @param assigneeId the ID of the user assigned to the issues
	 * @return List of IssueDetailsDTO for issues assigned to the user
	 * @throws InvalidUserException if the user does not exist
	 */
	List<IssueDetailsDTO> getIssuesByAssigneeId(int assigneeId);
}
