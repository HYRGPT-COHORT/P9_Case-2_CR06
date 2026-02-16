package com.issuemanagement.issue.DTO;

import java.util.Date;
import com.issuemanagement.issue.entity.Issue.IssuePriority;
import com.issuemanagement.issue.entity.Issue.IssueStatus;
import com.issuemanagement.issue.entity.Issue.IssueType;

/**
 * DTO for displaying issue details in responses.
 * Maps all fields from the Issue entity.
 * Used in GET endpoints and success responses.
 */
public class IssueDetailsDTO {

	private int id;
	private String summary;
	private String description;
	private IssueType type;
	private IssuePriority priority;
	private IssueStatus status;
	private int project;
	private int assignee;
	private int created_by;
	private Date created_on;
	private Date last_updated;
	private String sprint;
	private int story_point;
	private String tags;

	// Constructors
	public IssueDetailsDTO() {
		super();
	}

	public IssueDetailsDTO(int id, String summary, String description, IssueType type, IssuePriority priority,
			IssueStatus status, int project, int assignee, int created_by, Date created_on, Date last_updated,
			String sprint, int story_point, String tags) {
		super();
		this.id = id;
		this.summary = summary;
		this.description = description;
		this.type = type;
		this.priority = priority;
		this.status = status;
		this.project = project;
		this.assignee = assignee;
		this.created_by = created_by;
		this.created_on = created_on;
		this.last_updated = last_updated;
		this.sprint = sprint;
		this.story_point = story_point;
		this.tags = tags;
	}

	// Getters and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public int getProject() {
		return project;
	}

	public void setProject(int project) {
		this.project = project;
	}

	public int getAssignee() {
		return assignee;
	}

	public void setAssignee(int assignee) {
		this.assignee = assignee;
	}

	public int getCreated_by() {
		return created_by;
	}

	public void setCreated_by(int created_by) {
		this.created_by = created_by;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public Date getLast_updated() {
		return last_updated;
	}

	public void setLast_updated(Date last_updated) {
		this.last_updated = last_updated;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public int getStory_point() {
		return story_point;
	}

	public void setStory_point(int story_point) {
		this.story_point = story_point;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}
}
