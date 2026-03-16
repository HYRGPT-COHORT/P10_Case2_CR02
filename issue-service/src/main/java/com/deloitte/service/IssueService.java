package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Issue;

public interface IssueService {

	Issue getIssueById(int issueId);

	Issue updateIssueById(int issueId, IssueDto issueDto);

	List<Issue> getAllIssues();

	Issue createIssue(Issue issue);
	
	List<Issue> getIssuesByProjectId(int projectId);
	
	List<Issue> getIssuesByProjectOwnerId(int ownerId);
	
	List<Issue> getIssuesByAssigneeId(int assigneeId);

}
