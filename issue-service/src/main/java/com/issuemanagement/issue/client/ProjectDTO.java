package com.issuemanagement.issue.client;

import java.util.Date;

/**
 * Simple DTO to capture project details from the response.
 * Minimal representation needed for validation purposes.
 */
public class ProjectDTO {
	private int projectId;
	private String projectName;
	private int projectOwnerId;
	private Date startDate;
	private Date endDate;

	public ProjectDTO() {
	}

	public ProjectDTO(int projectId, String projectName, int projectOwnerId, Date startDate, Date endDate) {
		this.projectId = projectId;
		this.projectName = projectName;
		this.projectOwnerId = projectOwnerId;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getProjectOwnerId() {
		return projectOwnerId;
	}

	public void setProjectOwnerId(int projectOwnerId) {
		this.projectOwnerId = projectOwnerId;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
}
