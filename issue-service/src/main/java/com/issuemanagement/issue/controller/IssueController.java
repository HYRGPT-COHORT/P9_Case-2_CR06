package com.issuemanagement.issue.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import com.issuemanagement.issue.DTO.CreateIssueDTO;
import com.issuemanagement.issue.DTO.IssueDetailsDTO;
import com.issuemanagement.issue.DTO.IssueResponseDTO;
import com.issuemanagement.issue.DTO.UpdateIssueDTO;
import com.issuemanagement.issue.service.IssueService;

/**
 * REST Controller for issue management endpoints.
 * Handles all HTTP requests related to issues.
 * Provides endpoints for creating, retrieving, updating, and deleting issues.
 * Also provides inter-service endpoints to filter issues by project, owner, and assignee.
 */
@RestController
@RequestMapping("/api/issues")
public class IssueController {

	@Autowired
	private IssueService issueService;

	/**
	 * POST /api/issues
	 * Create a new issue with the provided details.
	 * Validates that the project and referenced users exist via inter-service calls.
	 *
	 * @param createIssueDTO the DTO with issue details, validated with @Valid
	 * @return ResponseEntity with 201 CREATED status and IssueResponseDTO containing the created issue
	 * @throws InvalidProjectException if project does not exist
	 * @throws InvalidUserException if assignee or creator does not exist
	 */
	@PostMapping
	public ResponseEntity<IssueResponseDTO> createIssue(@Valid @RequestBody CreateIssueDTO createIssueDTO) {
		IssueDetailsDTO createdIssue = issueService.createIssue(createIssueDTO);
		IssueResponseDTO response = new IssueResponseDTO("Issue created successfully", createdIssue);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	/**
	 * GET /api/issues
	 * Retrieve a list of all issues in the system.
	 *
	 * @return ResponseEntity with 200 OK and list of IssueDetailsDTO,
	 *         or 204 NO_CONTENT if no issues exist
	 */
	@GetMapping
	public ResponseEntity<List<IssueDetailsDTO>> getAllIssues() {
		List<IssueDetailsDTO> issues = issueService.getAllIssues();
		if (issues.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(issues);
	}

	/**
	 * GET /api/issues/{id}
	 * Retrieve a specific issue by its ID.
	 *
	 * @param id the ID of the issue to retrieve
	 * @return ResponseEntity with 200 OK and IssueDetailsDTO
	 * @throws IssueNotFoundException if issue does not exist
	 */
	@GetMapping("/{id}")
	public ResponseEntity<IssueDetailsDTO> getIssueById(@PathVariable int id) {
		IssueDetailsDTO issue = issueService.getIssueById(id);
		return ResponseEntity.status(HttpStatus.OK).body(issue);
	}

	/**
	 * PUT /api/issues/{id}
	 * Update an existing issue with new values.
	 * Only provided fields in the DTO are updated; others retain their current values.
	 *
	 * @param id the ID of the issue to update
	 * @param updateIssueDTO the DTO with field values to update
	 * @return ResponseEntity with 200 OK and updated IssueDetailsDTO
	 * @throws IssueNotFoundException if issue does not exist
	 * @throws InvalidUserException if new assignee does not exist
	 */
	@PutMapping("/{id}")
	public ResponseEntity<IssueDetailsDTO> updateIssue(@PathVariable int id, @Valid @RequestBody UpdateIssueDTO updateIssueDTO) {
		IssueDetailsDTO updatedIssue = issueService.updateIssue(id, updateIssueDTO);
		return ResponseEntity.status(HttpStatus.OK).body(updatedIssue);
	}

	/**
	 * DELETE /api/issues/{id}
	 * Delete an issue by its ID.
	 *
	 * @param id the ID of the issue to delete
	 * @return ResponseEntity with 204 NO_CONTENT
	 * @throws IssueNotFoundException if issue does not exist
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteIssue(@PathVariable int id) {
		issueService.deleteIssue(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	/**
	 * GET /api/issues/project/{projectId}
	 * Retrieve all issues for a specific project.
	 * This is an inter-service endpoint that validates the project exists
	 * by calling the project-service before returning issues.
	 *
	 * @param projectId the ID of the project
	 * @return ResponseEntity with 200 OK and list of IssueDetailsDTO
	 * @throws InvalidProjectException if project does not exist
	 */
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<IssueDetailsDTO>> getIssuesByProject(@PathVariable int projectId) {
		List<IssueDetailsDTO> issues = issueService.getIssuesByProjectId(projectId);
		if (issues.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(issues);
	}

	/**
	 * GET /api/issues/owner/{ownerId}
	 * Retrieve all issues created by a specific user.
	 * This is an inter-service endpoint that validates the user exists
	 * by calling the user-service before returning issues.
	 *
	 * @param ownerId the ID of the user who created the issues
	 * @return ResponseEntity with 200 OK and list of IssueDetailsDTO
	 * @throws InvalidUserException if user does not exist
	 */
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<IssueDetailsDTO>> getIssuesByOwner(@PathVariable int ownerId) {
		List<IssueDetailsDTO> issues = issueService.getIssuesByOwnerId(ownerId);
		if (issues.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(issues);
	}

	/**
	 * GET /api/issues/assignee/{assigneeId}
	 * Retrieve all issues assigned to a specific user.
	 * This is an inter-service endpoint that validates the user exists
	 * by calling the user-service before returning issues.
	 *
	 * @param assigneeId the ID of the user assigned to the issues
	 * @return ResponseEntity with 200 OK and list of IssueDetailsDTO
	 * @throws InvalidUserException if user does not exist
	 */
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<IssueDetailsDTO>> getIssuesByAssignee(@PathVariable int assigneeId) {
		List<IssueDetailsDTO> issues = issueService.getIssuesByAssigneeId(assigneeId);
		if (issues.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(issues);
	}
}
