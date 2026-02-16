package com.issuemanagement.issue.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.issuemanagement.issue.entity.Issue.IssuePriority;
import com.issuemanagement.issue.entity.Issue.IssueType;

/**
 * DTO for creating a new issue.
 * Used in POST /api/issues endpoint.
 * Contains validation annotations for input validation.
 */
public class CreateIssueDTO {

	@NotBlank(message = "Summary is required")
	private String summary;

	@NotBlank(message = "Description is required")
	private String description;

	@NotNull(message = "Type is required")
	private IssueType type;

	@NotNull(message = "Priority is required")
	private IssuePriority priority;

	@NotNull(message = "Project ID is required")
	@Min(value = 1, message = "Project ID must be greater than 0")
	private Integer project;

	@NotNull(message = "Assignee ID is required")
	@Min(value = 1, message = "Assignee ID must be greater than 0")
	private Integer assignee;

	@NotNull(message = "Creator ID is required")
	@Min(value = 1, message = "Creator ID must be greater than 0")
	private Integer created_by;

	private String sprint;

	@Min(value = 0, message = "Story points must be non-negative")
	private Integer story_point;

	private String tags;

	// Constructors
	public CreateIssueDTO() {
		super();
	}

	public CreateIssueDTO(String summary, String description, IssueType type, IssuePriority priority,
			Integer project, Integer assignee, Integer created_by, String sprint, Integer story_point, String tags) {
		super();
		this.summary = summary;
		this.description = description;
		this.type = type;
		this.priority = priority;
		this.project = project;
		this.assignee = assignee;
		this.created_by = created_by;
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

	public Integer getProject() {
		return project;
	}

	public void setProject(Integer project) {
		this.project = project;
	}

	public Integer getAssignee() {
		return assignee;
	}

	public void setAssignee(Integer assignee) {
		this.assignee = assignee;
	}

	public Integer getCreated_by() {
		return created_by;
	}

	public void setCreated_by(Integer created_by) {
		this.created_by = created_by;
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
