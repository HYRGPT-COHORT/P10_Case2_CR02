package com.deloitte.dto;

import java.util.List;

import com.deloitte.entity.Project;

public class ResponseBody {
	
	private Project project;
	private String message;
	
	public Project getProject() {
		return project;
	}
	public void setProject(Project project) {
		this.project = project;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

	
	

}
