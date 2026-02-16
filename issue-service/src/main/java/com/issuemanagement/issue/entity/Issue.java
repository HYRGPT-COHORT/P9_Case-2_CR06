package com.issuemanagement.issue.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.util.Date;

/**
 * Issue Entity representing a single issue/task in the system.
 * Maps to the 'issue' table in the database.
 * Contains all relevant issue tracking information.
 */
@Entity
@Table(name = "issue")
public class Issue {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false, length = 255)
	private String summary; // Title of the issue

	@Column(nullable = false, length = 255)
	private String description; // Detailed description

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private IssueType type; // TASK, BUG, or FEATURE

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private IssuePriority priority; // LOW, MEDIUM, or HIGH

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private IssueStatus status; // TO DO, DEVELOPMENT, TESTING, COMPLETED

	@Column(nullable = false)
	private int project; // Project ID (foreign key reference)

	@Column(nullable = false)
	private int assignee; // User ID assigned to work on this issue

	@Column(nullable = false)
	private int created_by; // User ID who created this issue

	@Temporal(TemporalType.DATE)
	@Column(nullable = false)
	private Date created_on; // Date when issue was created

	@Temporal(TemporalType.DATE)
	@Column(nullable = true)
	private Date last_updated; // Date when issue was last updated

	@Column(nullable = true, length = 255)
	private String sprint; // Sprint name or identifier

	@Column(nullable = true)
	private int story_point; // Estimated effort points

	@Column(nullable = true, length = 255)
	private String tags; // Comma-separated tags for categorization

	// Enums for type, priority, and status
	public enum IssueType {
		TASK, BUG, FEATURE
	}

	public enum IssuePriority {
		LOW, MEDIUM, HIGH
	}

	public enum IssueStatus {
		TO_DO, DEVELOPMENT, TESTING, COMPLETED
	}

	// Constructors
	public Issue() {
		super();
		this.status = IssueStatus.TO_DO;
		this.created_on = new Date();
		this.type = IssueType.TASK;
		this.priority = IssuePriority.MEDIUM;
	}

	public Issue(String summary, String description, IssueType type, IssuePriority priority,
			IssueStatus status, int project, int assignee, int created_by, Date created_on,
			Date last_updated, String sprint, int story_point, String tags) {
		super();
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

	@Override
	public String toString() {
		return "Issue [id=" + id + ", summary=" + summary + ", description=" + description + ", type=" + type
				+ ", priority=" + priority + ", status=" + status + ", project=" + project + ", assignee=" + assignee
				+ ", created_by=" + created_by + ", created_on=" + created_on + ", last_updated=" + last_updated
				+ ", sprint=" + sprint + ", story_point=" + story_point + ", tags=" + tags + "]";
	}
}
