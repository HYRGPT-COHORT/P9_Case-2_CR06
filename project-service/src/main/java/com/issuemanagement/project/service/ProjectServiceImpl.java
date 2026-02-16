package com.issuemanagement.project.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.issuemanagement.project.DTO.CreateProjectDTO;
import com.issuemanagement.project.DTO.IssueDTO;
import com.issuemanagement.project.DTO.ProjectDTO;
import com.issuemanagement.project.DTO.UserDTO;
import com.issuemanagement.project.entity.Project;
import com.issuemanagement.project.exception.InvalidDateRangeException;
import com.issuemanagement.project.exception.IssueNotFoundException;
import com.issuemanagement.project.exception.ProjectAlreadyExistsException;
import com.issuemanagement.project.exception.ProjectNotFoundException;
import com.issuemanagement.project.exception.UserNotFoundException;
import com.issuemanagement.project.feign.IssueFeign;
import com.issuemanagement.project.feign.UserFeign;
import com.issuemanagement.project.repository.ProjectRepository;

import feign.FeignException;
/**
 * 
 */
/**
 * 
 */
@Service
public class ProjectServiceImpl implements ProjectService {
	
	@Autowired
	ProjectRepository projectRepository;
	
	@Autowired
	ModelMapper modelMapper;
	
	@Autowired
	IssueFeign issueFeign;
	
	@Autowired
	UserFeign userFeign;
	
	@Override
	public List<ProjectDTO> getAllProjects() {
		return projectRepository.findAll().stream()
				.map(project -> modelMapper.map(project, ProjectDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public ProjectDTO createProject(CreateProjectDTO createProjectDTO) throws ProjectAlreadyExistsException, UserNotFoundException, InvalidDateRangeException {
		// Validate date range
		if (createProjectDTO.getStartDate() != null && createProjectDTO.getEndDate() != null 
				&& createProjectDTO.getEndDate().before(createProjectDTO.getStartDate())) {
			throw new InvalidDateRangeException("End date cannot be before start date");
		}
		
		// Validate that the owner exists by calling user-service
		int ownerId = createProjectDTO.getProjectOwnerId();
		try {
			ResponseEntity<UserDTO> userResponse = userFeign.getUserById(ownerId);
			if (userResponse.getBody() == null) {
				throw new UserNotFoundException("User with ID " + ownerId + " not found");
			}
		} catch (FeignException.NotFound e) {
			throw new UserNotFoundException("User with ID " + ownerId + " not found");
		}
		
		if (projectRepository.findByProjectName(createProjectDTO.getProjectName()).isPresent()) {
			throw new ProjectAlreadyExistsException("Project with same name " + createProjectDTO.getProjectName() + " already exists");
		}
		Project project = modelMapper.map(createProjectDTO, Project.class);
		project.setProjectId(0); // Ensure new entity
		Project savedProject = projectRepository.save(project);
		return modelMapper.map(savedProject, ProjectDTO.class);
	}

	/**
	 *
	 */
	@Override
	public ProjectDTO getProjectById(int id) throws ProjectNotFoundException {
		Project project = projectRepository.findById(id)
				.orElseThrow(() -> new ProjectNotFoundException("Project with ID " + id + " not found"));

			return modelMapper.map(project, ProjectDTO.class);
	}
	
	
	/**
	 *
	 */
	@Override
	public CreateProjectDTO updateProject(int id, CreateProjectDTO projectDTO) throws ProjectNotFoundException, InvalidDateRangeException {
		// Validate date range
		if (projectDTO.getStartDate() != null && projectDTO.getEndDate() != null 
				&& projectDTO.getEndDate().before(projectDTO.getStartDate())) {
			throw new InvalidDateRangeException("End date cannot be before start date");
		}
		
		Project existingProject = projectRepository.findById(id)
				.orElseThrow(() -> new ProjectNotFoundException("Project with id " + id + " not found"));
		
		// Update fields from DTO to existing entity
		existingProject.setProjectName(projectDTO.getProjectName());
		existingProject.setProjectOwnerId(projectDTO.getProjectOwnerId());
		existingProject.setStartDate(projectDTO.getStartDate());
		existingProject.setEndDate(projectDTO.getEndDate());
		
		Project updatedProject = projectRepository.save(existingProject);
		return modelMapper.map(updatedProject, CreateProjectDTO.class);
		
	}

	@Override
	public void deleteProject(int id) throws ProjectNotFoundException {
        Project existingProject = projectRepository.findById(id)
                 .orElseThrow(() -> new ProjectNotFoundException("Project with id " + id + " not found"));
        projectRepository.delete(existingProject);
	
	}

	@Override
	public List<IssueDTO> getIssuesByProjectId(int id) throws ProjectNotFoundException, IssueNotFoundException {
		if (projectRepository.findById(id).isEmpty())
			throw new ProjectNotFoundException("Project with ID " + id + " not found");
		ResponseEntity<List<IssueDTO>> response = issueFeign.getIssuesByProject(id);
		List<IssueDTO> issues = response.getBody();
		if (issues == null || issues.isEmpty()) {
			throw new IssueNotFoundException("No issues found for project with ID " + id);
		}
		return issues;
		
	}

	@Override
	public List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException, IssueNotFoundException {
		// Find project by name to get its ID
		Project project = projectRepository.findByProjectName(projectName)
				.orElseThrow(() -> new ProjectNotFoundException("Project with name '" + projectName + "' not found"));
		
		// Use existing Feign method with the project ID
		ResponseEntity<List<IssueDTO>> response = issueFeign.getIssuesByProject(project.getProjectId());
		List<IssueDTO> issues = response.getBody();
		if (issues == null || issues.isEmpty()) {
			throw new IssueNotFoundException("No issues found for project '" + projectName + "'");
		}
		return issues;
	}

	@Override
	public List<ProjectDTO> getProjectsByOwnerId(int ownerId) throws ProjectNotFoundException {
		List<Project> projects = projectRepository.findByProjectOwnerId(ownerId);
		if (projects.isEmpty()) {
			throw new ProjectNotFoundException("No projects found for owner with ID " + ownerId);
		}
		return projects.stream()
				.map(project -> modelMapper.map(project, ProjectDTO.class))
				.collect(Collectors.toList());
	}

}