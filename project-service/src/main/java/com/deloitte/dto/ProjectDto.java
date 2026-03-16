package com.deloitte.dto;

import java.time.LocalDate;



public class ProjectDto {
	
	
	private String projectName;

	private int projectOwnerId;

	private LocalDate startDate;

	private LocalDate endDate;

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

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	

}
