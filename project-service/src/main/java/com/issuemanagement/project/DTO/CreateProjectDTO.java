package com.issuemanagement.project.DTO;

import java.util.Date;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO for creating a project (no projectId).
 */
public class CreateProjectDTO {
    @NotBlank(message = "Project name is required")
    private String projectName;
    
    @NotNull(message = "Project owner ID is required")
    private Integer projectOwnerId;
    
    private Date startDate;
    private Date endDate;

    public CreateProjectDTO() {
    }

    public CreateProjectDTO(String projectName, Integer projectOwnerId, Date startDate, Date endDate) {
        this.projectName = projectName;
        this.projectOwnerId = projectOwnerId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Integer getProjectOwnerId() {
        return projectOwnerId;
    }

    public void setProjectOwnerId(Integer projectOwnerId) {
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
