package com.issuemanagement.issue.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.issuemanagement.issue.entity.Issue;

/**
 * JPA Repository for Issue entity.
 * Provides database access and query operations for issues.
 * Extends JpaRepository for standard CRUD operations.
 * Uses @Query annotations to handle underscore field names (created_by).
 */
@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer> {

	/**
	 * Find all issues belonging to a specific project.
	 *
	 * @param project the project ID to filter by
	 * @return List of issues for the given project
	 */
	@Query("SELECT i FROM Issue i WHERE i.project = :project")
	List<Issue> findByProject(@Param("project") int project);

	/**
	 * Find all issues created by a specific user.
	 * Uses @Query to handle the created_by field with underscore.
	 *
	 * @param createdBy the user ID who created the issues
	 * @return List of issues created by the given user
	 */
	@Query("SELECT i FROM Issue i WHERE i.created_by = :createdBy")
	List<Issue> findByCreated_by(@Param("createdBy") int createdBy);

	/**
	 * Find all issues assigned to a specific user.
	 *
	 * @param assignee the user ID assigned to the issues
	 * @return List of issues assigned to the given user
	 */
	@Query("SELECT i FROM Issue i WHERE i.assignee = :assignee")
	List<Issue> findByAssignee(@Param("assignee") int assignee);
}
