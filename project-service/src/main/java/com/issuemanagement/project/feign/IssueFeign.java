package com.issuemanagement.project.feign;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.issuemanagement.project.DTO.IssueDTO;



@FeignClient(name = "issue-service")
public interface IssueFeign {
	@GetMapping("/api/issues/project/{projectId}")
	public ResponseEntity<List<IssueDTO>> getIssuesByProject(@PathVariable int projectId);
}
