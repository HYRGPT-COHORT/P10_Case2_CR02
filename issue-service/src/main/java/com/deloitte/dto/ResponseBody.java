package com.deloitte.dto;

import com.deloitte.entity.Issue;

public class ResponseBody {
	
	private Issue issue;
	private String message;
	public Issue getIssue() {
		return issue;
	}
	public void setIssue(Issue issue) {
		this.issue = issue;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	

}
