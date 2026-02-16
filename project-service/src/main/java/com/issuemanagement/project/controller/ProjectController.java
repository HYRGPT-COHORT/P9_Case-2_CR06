package com.issuemanagement.project.controller;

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

import com.issuemanagement.project.DTO.CreateProjectDTO;
import com.issuemanagement.project.DTO.IssueDTO;
import com.issuemanagement.project.DTO.ProjectDTO;
import com.issuemanagement.project.exception.InvalidDateRangeException;
import com.issuemanagement.project.exception.IssueNotFoundException;
import com.issuemanagement.project.exception.ProjectAlreadyExistsException;
import com.issuemanagement.project.exception.ProjectNotFoundException;
import com.issuemanagement.project.exception.UserNotFoundException;
import com.issuemanagement.project.service.ProjectService;

		@RestController
@RequestMapping("/api/projects")
public class ProjectController {
	
	@Autowired
	private ProjectService projectService;
	
	//1.get mapping /api/projects
	/**
	 * Retrieve all projects.
	 * @return
	 */
	@GetMapping
	public ResponseEntity<List<ProjectDTO>> getAllProjects() {
		
		List<ProjectDTO> projects = projectService.getAllProjects();
		if (projects.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(projects);
	}
	
	//2.post mapping /api/projects
	@PostMapping
	public ResponseEntity<ProjectDTO> createProject(@Valid @RequestBody CreateProjectDTO createprojectDTO) throws ProjectAlreadyExistsException, UserNotFoundException, InvalidDateRangeException {
		ProjectDTO createdProject = projectService.createProject(createprojectDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
	}
	
	//3.get mapping /api/projects/{id}
	/**
	 * 
	 * @param id
	 * @return
	 * @throws ProjectNotFoundException
	 */
	@GetMapping("/{id}")
	public ResponseEntity<ProjectDTO> getProjectById(@PathVariable int id) throws ProjectNotFoundException {
		ProjectDTO project = projectService.getProjectById(id);
		return ResponseEntity.ok(project);
	}
	
	//4.put mapping /api/projects/{id}
	@PutMapping("/{id}")
	public ResponseEntity<CreateProjectDTO> updateProject(@PathVariable int id, @RequestBody CreateProjectDTO projectDTO) throws ProjectNotFoundException, InvalidDateRangeException {
		CreateProjectDTO updatedProject = projectService.updateProject(id, projectDTO);
		return ResponseEntity.ok(updatedProject);
	}
	
	//5.delete mapping /api/projects/{id}
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProject(@PathVariable int id) throws ProjectNotFoundException {
		projectService.deleteProject(id);
		return ResponseEntity.noContent().build();
	}
	//6.get mapping /api/projects/{id}/issues - interservice communication with IssueController to get issues for a project
	@GetMapping("/{projectId}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByProjectId(@PathVariable int projectId) throws ProjectNotFoundException, IssueNotFoundException {
		List<IssueDTO> issues = projectService.getIssuesByProjectId(projectId);
		return ResponseEntity.ok(issues);
	}
	
	//7.get mapping /api/projects/{projectName}/issues - interservice communication with IssueController to get issues for a project by project name
	@GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<List<IssueDTO>> getIssuesByProjectName(@PathVariable String projectName)
			throws ProjectNotFoundException, IssueNotFoundException {
		List<IssueDTO> issues = projectService.getIssuesByProjectName(projectName);
		return ResponseEntity.ok(issues);
	}
	//8.get mapping /api/projects/owner/{ownerId} - get projects by owner id
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<ProjectDTO>> getProjectsByOwnerId(@PathVariable int ownerId) throws ProjectNotFoundException {
		List<ProjectDTO> projects = projectService.getProjectsByOwnerId(ownerId);
		return ResponseEntity.ok(projects);
	}
	
	
}