package com.issuemanagement.issue.DTO;

import jakarta.validation.constraints.Min;
import com.issuemanagement.issue.entity.Issue.IssuePriority;
import com.issuemanagement.issue.entity.Issue.IssueStatus;
import com.issuemanagement.issue.entity.Issue.IssueType;

/**
 * DTO for updating an existing issue.
 * Used in PUT /api/issues/{id} endpoint.
 * All fields are optional to allow partial updates.
 */
public class UpdateIssueDTO {

	private String summary;

	private String description;

	private IssueType type;

	private IssuePriority priority;

	private IssueStatus status;

	@Min(value = 1, message = "Assignee ID must be greater than 0")
	private Integer assignee;

	private String sprint;

	@Min(value = 0, message = "Story points must be non-negative")
	private Integer story_point;

	private String tags;

	// Constructors
	public UpdateIssueDTO() {
		super();
	}

	public UpdateIssueDTO(String summary, String description, IssueType type, IssuePriority priority,
			IssueStatus status, Integer assignee, String sprint, Integer story_point, String tags) {
		super();
		this.summary = summary;
		this.description = description;
		this.type = type;
		this.priority = priority;
		this.status = status;
		this.assignee = assignee;
		this.sprint = sprint;
		this.story_point = story_point;
		this.tags = tags;
	}

	// Getters and Setters
	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public IssueType getType() {
		return type;
	}

	public void setType(IssueType type) {
		this.type = type;
	}

	public IssuePriority getPriority() {
		return priority;
	}

	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}

	public IssueStatus getStatus() {
		return status;
	}

	public void setStatus(IssueStatus status) {
		this.status = status;
	}

	public Integer getAssignee() {
		return assignee;
	}

	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public Integer getStory_point() {
		return story_point;
	}

	public void setStory_point(Integer story_point) {
		this.story_point = story_point;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}
}
