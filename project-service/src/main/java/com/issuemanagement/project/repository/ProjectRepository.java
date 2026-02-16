package com.issuemanagement.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.issuemanagement.project.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {
	Optional<Project> findByProjectName(String projectName);
	
	List<Project> findByProjectOwnerId(Integer ownerId);
}
