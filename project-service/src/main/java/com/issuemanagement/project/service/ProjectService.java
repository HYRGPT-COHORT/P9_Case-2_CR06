package com.issuemanagement.project.service;

import java.util.List;

import com.issuemanagement.project.DTO.CreateProjectDTO;
import com.issuemanagement.project.DTO.IssueDTO;
import com.issuemanagement.project.DTO.ProjectDTO;
import com.issuemanagement.project.exception.InvalidDateRangeException;
import com.issuemanagement.project.exception.IssueNotFoundException;
import com.issuemanagement.project.exception.ProjectAlreadyExistsException;
import com.issuemanagement.project.exception.ProjectNotFoundException;
import com.issuemanagement.project.exception.UserNotFoundException;

public interface ProjectService {

	List<ProjectDTO> getAllProjects();

	ProjectDTO createProject(CreateProjectDTO projectDTO) throws ProjectAlreadyExistsException, UserNotFoundException, InvalidDateRangeException;

	ProjectDTO getProjectById(int id) throws ProjectNotFoundException;

	CreateProjectDTO updateProject(int id, CreateProjectDTO projectDTO) throws ProjectNotFoundException, InvalidDateRangeException;

	void deleteProject(int id) throws ProjectNotFoundException;

	List<IssueDTO> getIssuesByProjectId(int id) throws ProjectNotFoundException, IssueNotFoundException;

	List<IssueDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException, IssueNotFoundException;

	List<ProjectDTO> getProjectsByOwnerId(int ownerId) throws ProjectNotFoundException;

}
