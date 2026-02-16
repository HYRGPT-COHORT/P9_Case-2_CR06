package com.issuemanagement.project.DTO;

import java.util.Date;

/**
 * DTO to represent issue information when retrieving issues assigned to a user.
 * Used for inter-service communication between user-service and issue-service.
 * Maps to the IssueDetailsDTO from issue-service.
 */
public class IssueDTO {

	private int id;
	private String summary;
	private String description;
	private String type; // TASK, BUG, FEATURE
	private String priority; // LOW, MEDIUM, HIGH
	private String status; // TO_DO, DEVELOPMENT, TESTING, COMPLETED
	private int project;
	private int assignee;
	private int created_by;
	private Date created_on;
	private Date last_updated;
	private String sprint;
	private int story_point;
	private String tags;

	// Constructors
	public IssueDTO() {
		super();
	}

	public IssueDTO(int id, String summary, String description, String type, String priority, String status,
			int project, int assignee, int created_by, Date created_on, Date last_updated, String sprint,
			int story_point, String tags) {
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

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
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

