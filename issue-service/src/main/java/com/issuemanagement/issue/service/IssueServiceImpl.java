package com.issuemanagement.issue.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.issuemanagement.issue.DTO.CreateIssueDTO;
import com.issuemanagement.issue.DTO.IssueDetailsDTO;
import com.issuemanagement.issue.DTO.UpdateIssueDTO;
import com.issuemanagement.issue.client.ProjectServiceClient;
import com.issuemanagement.issue.client.UserServiceClient;
import com.issuemanagement.issue.entity.Issue;
import com.issuemanagement.issue.exception.InvalidProjectException;
import com.issuemanagement.issue.exception.InvalidUserException;
import com.issuemanagement.issue.exception.IssueNotFoundException;
import com.issuemanagement.issue.exception.ServiceUnavailableException;
import com.issuemanagement.issue.repository.IssueRepository;
import feign.FeignException;

/**
 * Service implementation for issue management.
 * Handles all business logic for creating, retrieving, updating, and deleting issues.
 * Performs inter-service validation via Feign clients to ensure data consistency.
 */
@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	private IssueRepository issueRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private UserServiceClient userServiceClient;

	@Autowired
	private ProjectServiceClient projectServiceClient;

	/**
	 * Create a new issue with validation of referenced entities.
	 * Before creation, validates that:
	 * - The project exists (via ProjectServiceClient)
	 * - The assignee user exists (via UserServiceClient)
	 * - The creator user exists (via UserServiceClient)
	 *
	 * @param createIssueDTO the DTO with issue details
	 * @return IssueDetailsDTO with the created issue
	 * @throws InvalidProjectException if project does not exist
	 * @throws InvalidUserException if assignee or creator does not exist
	 */
	@Override
	public IssueDetailsDTO createIssue(CreateIssueDTO createIssueDTO) {
		// Validate that the project exists
		try {
			projectServiceClient.getProjectById(createIssueDTO.getProject());
		} catch (FeignException.NotFound ex) {
			// Project does not exist (404 from project-service)
			throw new InvalidProjectException("Project with ID " + createIssueDTO.getProject() + " does not exist");
		} catch (FeignException ex) {
			// Service unavailable or other error
			throw new ServiceUnavailableException("Project service is unavailable. Please try again later.");
		}

		// Validate that the assignee user exists
		try {
			userServiceClient.getUserById(createIssueDTO.getAssignee());
		} catch (FeignException.NotFound ex) {
			// User does not exist (404 from user-service)
			throw new InvalidUserException("User with ID " + createIssueDTO.getAssignee() + " (assignee) does not exist");
		} catch (FeignException ex) {
			// Service unavailable or other error
			throw new ServiceUnavailableException("User service is unavailable. Please try again later.");
		}

		// Validate that the creator user exists
		try {
			userServiceClient.getUserById(createIssueDTO.getCreated_by());
		} catch (FeignException.NotFound ex) {
			// User does not exist (404 from user-service)
			throw new InvalidUserException("User with ID " + createIssueDTO.getCreated_by() + " (creator) does not exist");
		} catch (FeignException ex) {
			// Service unavailable or other error
			throw new ServiceUnavailableException("User service is unavailable. Please try again later.");
		}

		// All validations passed - create the issue
		Issue issue = modelMapper.map(createIssueDTO, Issue.class);
		issue.setCreated_on(new Date()); // Set creation timestamp
		issue.setStatus(Issue.IssueStatus.TO_DO); // Default status
		issue.setType(createIssueDTO.getType()); // Ensure type is set
		issue.setPriority(createIssueDTO.getPriority()); // Ensure priority is set

		Issue savedIssue = issueRepository.save(issue);
		return modelMapper.map(savedIssue, IssueDetailsDTO.class);
	}

	/**
	 * Retrieve a single issue by ID.
	 *
	 * @param id the issue ID
	 * @return IssueDetailsDTO with issue information
	 * @throws IssueNotFoundException if issue does not exist
	 */
	@Override
	public IssueDetailsDTO getIssueById(int id) {
		Issue issue = issueRepository.findById(id)
			.orElseThrow(() -> new IssueNotFoundException("Issue with ID " + id + " not found"));

		return modelMapper.map(issue, IssueDetailsDTO.class);
	}

	/**
	 * Retrieve all issues in the system.
	 *
	 * @return List of all issues
	 */
	@Override
	public List<IssueDetailsDTO> getAllIssues() {
		List<Issue> issues = issueRepository.findAll();
		return issues.stream()
			.map(issue -> modelMapper.map(issue, IssueDetailsDTO.class))
			.collect(Collectors.toList());
	}

	/**
	 * Update an existing issue with new values.
	 * Only updates fields that are provided in the DTO (non-null values).
	 * If a new assignee is provided, validates that user exists.
	 *
	 * @param id the issue ID to update
	 * @param updateIssueDTO the DTO with fields to update
	 * @return IssueDetailsDTO with updated issue information
	 * @throws IssueNotFoundException if issue does not exist
	 * @throws InvalidUserException if new assignee does not exist
	 */
	@Override
	public IssueDetailsDTO updateIssue(int id, UpdateIssueDTO updateIssueDTO) {
		Issue issue = issueRepository.findById(id)
			.orElseThrow(() -> new IssueNotFoundException("Issue with ID " + id + " not found"));

		// If assignee is being changed, validate the new assignee exists
		if (updateIssueDTO.getAssignee() != null && updateIssueDTO.getAssignee() > 0) {
			try {
				userServiceClient.getUserById(updateIssueDTO.getAssignee());
			} catch (FeignException.NotFound ex) {
				// User does not exist (404 from user-service)
				throw new InvalidUserException("User with ID " + updateIssueDTO.getAssignee() + " (assignee) does not exist");
			} catch (FeignException ex) {
				// Service unavailable or other error
				throw new ServiceUnavailableException("User service is unavailable. Please try again later.");
			}
		}

		// Update only non-null fields from the DTO
		if (updateIssueDTO.getSummary() != null) {
			issue.setSummary(updateIssueDTO.getSummary());
		}
		if (updateIssueDTO.getDescription() != null) {
			issue.setDescription(updateIssueDTO.getDescription());
		}
		if (updateIssueDTO.getType() != null) {
			issue.setType(updateIssueDTO.getType());
		}
		if (updateIssueDTO.getPriority() != null) {
			issue.setPriority(updateIssueDTO.getPriority());
		}
		if (updateIssueDTO.getStatus() != null) {
			issue.setStatus(updateIssueDTO.getStatus());
		}
		if (updateIssueDTO.getAssignee() != null && updateIssueDTO.getAssignee() > 0) {
			issue.setAssignee(updateIssueDTO.getAssignee());
		}
		if (updateIssueDTO.getSprint() != null) {
			issue.setSprint(updateIssueDTO.getSprint());
		}
		if (updateIssueDTO.getStory_point() != null && updateIssueDTO.getStory_point() > 0) {
			issue.setStory_point(updateIssueDTO.getStory_point());
		}
		if (updateIssueDTO.getTags() != null) {
			issue.setTags(updateIssueDTO.getTags());
		}

		// Update the last_updated timestamp
		issue.setLast_updated(new Date());

		Issue updatedIssue = issueRepository.save(issue);
		return modelMapper.map(updatedIssue, IssueDetailsDTO.class);
	}

	/**
	 * Delete an issue by ID.
	 *
	 * @param id the issue ID to delete
	 * @throws IssueNotFoundException if issue does not exist
	 */
	@Override
	public void deleteIssue(int id) {
		Issue issue = issueRepository.findById(id)
			.orElseThrow(() -> new IssueNotFoundException("Issue with ID " + id + " not found"));

		issueRepository.delete(issue);
	}

	/**
	 * Retrieve all issues for a specific project.
	 * Validates that the project exists before returning issues.
	 *
	 * @param projectId the project ID
	 * @return List of issues in the project
	 * @throws InvalidProjectException if project does not exist
	 */
	@Override
	public List<IssueDetailsDTO> getIssuesByProjectId(int projectId) {
		// Validate project exists
		try {
			projectServiceClient.getProjectById(projectId);
		} catch (FeignException.NotFound ex) {
			// Project does not exist (404 from project-service)
			throw new InvalidProjectException("Project with ID " + projectId + " does not exist");
		} catch (FeignException ex) {
			// Service unavailable or other error
			throw new ServiceUnavailableException("Project service is unavailable. Please try again later.");
		}

		List<Issue> issues = issueRepository.findByProject(projectId);
		return issues.stream()
			.map(issue -> modelMapper.map(issue, IssueDetailsDTO.class))
			.collect(Collectors.toList());
	}

	/**
	 * Retrieve all issues created by a specific user.
	 * Validates that the user exists before returning issues.
	 *
	 * @param ownerId the user ID
	 * @return List of issues created by the user
	 * @throws InvalidUserException if user does not exist
	 */
	@Override
	public List<IssueDetailsDTO> getIssuesByOwnerId(int ownerId) {
		// Validate user exists
		try {
			userServiceClient.getUserById(ownerId);
		} catch (FeignException.NotFound ex) {
			// User does not exist (404 from user-service)
			throw new InvalidUserException("User with ID " + ownerId + " does not exist");
		} catch (FeignException ex) {
			// Service unavailable or other error
			throw new ServiceUnavailableException("User service is unavailable. Please try again later.");
		}

		List<Issue> issues = issueRepository.findByCreated_by(ownerId);
		return issues.stream()
			.map(issue -> modelMapper.map(issue, IssueDetailsDTO.class))
			.collect(Collectors.toList());
	}

	/**
	 * Retrieve all issues assigned to a specific user.
	 * Validates that the user exists before returning issues.
	 *
	 * @param assigneeId the user ID
	 * @return List of issues assigned to the user
	 * @throws InvalidUserException if user does not exist
	 */
	@Override
	public List<IssueDetailsDTO> getIssuesByAssigneeId(int assigneeId) {
		// Validate user exists
		try {
			userServiceClient.getUserById(assigneeId);
		} catch (FeignException.NotFound ex) {
			// User does not exist (404 from user-service)
			throw new InvalidUserException("User with ID " + assigneeId + " does not exist");
		} catch (FeignException ex) {
			// Service unavailable or other error
			throw new ServiceUnavailableException("User service is unavailable. Please try again later.");
		}

		List<Issue> issues = issueRepository.findByAssignee(assigneeId);
		return issues.stream()
			.map(issue -> modelMapper.map(issue, IssueDetailsDTO.class))
			.collect(Collectors.toList());
	}
}
