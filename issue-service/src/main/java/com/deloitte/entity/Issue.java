package com.deloitte.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Issue {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="issue_id")
	private int issueId;

	
	@Column(name = "project_id", nullable = false)
	private int projectId;

	@Column(name = "summary", nullable = false, length = 255)
	private String summary;

	@Column(name = "description", nullable = false, length = 255)
	private String description;
    
	@Enumerated(EnumType.STRING)
	@Column(name = "priority", nullable = false)
	private Priority priority; // HIGH, MEDIUM, LOW
    
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private Status status; // TO_DO, IN_PROGRESS, CLOSED

	@Enumerated(EnumType.STRING)
	@Column(name = "type", nullable = false)
	private Type type; // BUG, TASK, FEATURE

	@Column(name = "assignee_id", nullable = false)
	private int assigneeId;

	@Column(name = "created_by", nullable = false)
	private int createdBy;

	@Column(name = "created_on", nullable = false)
	private LocalDate createdOn;

	@Column(name = "last_updated", nullable = false)
	private LocalDate lastUpdated;

	@Column(name = "sprint", nullable = false, length = 255)
	private String sprint;

	@Column(name = "story_point",nullable = false)
	private int storyPoint;

	@Column(name = "tags", nullable = false, length = 255)
	private String tags;

	public int getIssueId() {
		return issueId;
	}

	public void setIssueId(int issueId) {
		this.issueId = issueId;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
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

	public Priority getPriority() {
		return priority;
	}

	public void setPriority(Priority priority) {
		this.priority = priority;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public Type getType() {
		return type;
	}

	public void setType(Type type) {
		this.type = type;
	}

	public int getAssigneeId() {
		return assigneeId;
	}

	public void setAssigneeId(int assigneeId) {
		this.assigneeId = assigneeId;
	}

	public int getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(int createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDate getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}

	public LocalDate getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDate lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public String getSprint() {
		return sprint;
	}

	public void setSprint(String sprint) {
		this.sprint = sprint;
	}

	public int getStoryPoint() {
		return storyPoint;
	}

	public void setStoryPoint(int storyPoint) {
		this.storyPoint = storyPoint;
	}

	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}

}
