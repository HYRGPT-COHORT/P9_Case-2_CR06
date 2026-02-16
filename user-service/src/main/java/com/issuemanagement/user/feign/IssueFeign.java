package com.issuemanagement.user.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.issuemanagement.user.DTO.IssueDTO;


@FeignClient(name = "issue-service")
public interface IssueFeign {
	@GetMapping("/api/issues/assignee/{assigneeId}")
	public ResponseEntity<List<IssueDTO>> getIssuesByAssignee(@PathVariable int assigneeId);
}
