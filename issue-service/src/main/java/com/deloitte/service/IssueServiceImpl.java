package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.IssueDto;
import com.deloitte.entity.Issue;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.respository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	IssueRepository issueRepository;

	@Override
	public Issue getIssueById(int issueId) {
        
		return issueRepository.findById(issueId).orElse(null);
	}

	@Override
	public Issue updateIssueById(int issueId, IssueDto issueDto) {
		Issue existingIssue = issueRepository.findById(issueId).orElse(null);

		if (existingIssue == null) {
			throw new ResourceNotFoundException("Issue not found with IssueId: " + issueId);
		}

		// Update existing issue with new data
		existingIssue.setProjectId(issueDto.getProjectId());
		existingIssue.setSummary(issueDto.getSummary());
		existingIssue.setDescription(issueDto.getDescription());
		existingIssue.setPriority(issueDto.getPriority());
		existingIssue.setStatus(issueDto.getStatus());
		existingIssue.setType(issueDto.getType());
		existingIssue.setAssigneeId(issueDto.getAssigneeId());
		existingIssue.setCreatedBy(issueDto.getCreatedBy());
		existingIssue.setCreatedOn(issueDto.getCreatedOn());
		existingIssue.setLastUpdated(issueDto.getLastUpdated()); 
		existingIssue.setSprint(issueDto.getSprint());
		existingIssue.setStoryPoint(issueDto.getStoryPoint());
		existingIssue.setTags(issueDto.getTags());

		// Save and return updated issue
		return issueRepository.save(existingIssue);
	}

	@Override
	public List<Issue> getAllIssues() {
		return issueRepository.findAll();
	}

	@Override
	public Issue createIssue(Issue issue) {
		
		return issueRepository.save(issue);
	}

	@Override
	public List<Issue> getIssuesByProjectId(int projectId) {
		return issueRepository.findByProjectId(projectId);
	}

	@Override
	public List<Issue> getIssuesByProjectOwnerId(int ownerId) {
		return issueRepository.findByCreatedBy(ownerId);
	}

	@Override
	public List<Issue> getIssuesByAssigneeId(int assigneeId) {
		return issueRepository.findByAssigneeId(assigneeId);
	}

}
