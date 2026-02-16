package com.issuemanagement.user.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.issuemanagement.user.DTO.ProjectDTO;

@FeignClient(name = "project-service")
public interface ProjectFeign {
	@GetMapping("/api/projects/{id}")
	public ResponseEntity<ProjectDTO> getProjectById(@PathVariable int id);
}
