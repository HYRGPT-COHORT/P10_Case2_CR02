package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.ResponseBody;
import com.deloitte.dto.IssueDto;

import com.deloitte.entity.Issue;

import com.deloitte.service.IssueService;

@RestController
@RequestMapping("${endpoint.issue.root}")
public class IssueController {

	// Initialize Logger
	private static final Logger logger = LoggerFactory.getLogger(IssueController.class);
	
	@Autowired
	IssueService issueService;

	//Fetching issue by issueId
	@GetMapping("${endpoint.issue.id}")
	public ResponseEntity<ResponseBody> getIssueById(@PathVariable int issueId) {
		logger.info("Fetching issue details for ID: {}", issueId);
		Issue issue = issueService.getIssueById(issueId);
		ResponseBody responseBody = new ResponseBody();
		responseBody.setIssue(issue);

		if (issue != null) {
			logger.info("Issue ID: {} found", issueId);
			responseBody.setMessage("Issue found");
			return ResponseEntity.ok(responseBody);
		}
		logger.warn("Issue ID: {} not found", issueId);
		responseBody.setMessage("Issue not found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseBody);
	}

	//updating the issues by issueId
	@PutMapping("${endpoint.issue.update}")
	public ResponseEntity<String> updateProject(@PathVariable int issueId, @RequestBody IssueDto updateIssueDto) {
		logger.info("Updating issue ID: {}", issueId);
        Issue updatedIssue = issueService.updateIssueById(issueId, updateIssueDto);
		logger.info("Issue ID: {} updated successfully", issueId);
		return ResponseEntity.ok("Issue Updated Successfully");
	}

	//Details of all issues
	@GetMapping("")
	public ResponseEntity<List<Issue>> getAllIssues() {
		logger.info("Request to fetch all issues");
		List<Issue> issues = issueService.getAllIssues();

		if (issues == null || issues.isEmpty()) {
			logger.warn("No issues found in the system");
			return ResponseEntity.noContent().build();
		}
		logger.info("Successfully retrieved {} issues", issues.size());
		return ResponseEntity.ok(issues);
	}

	//creating the issues
	@PostMapping("")
	public ResponseEntity<String> createIssue(@RequestBody Issue issue) {
		logger.info("Creating new issue with summary: {}", issue.getSummary());
		Issue createdIssue = issueService.createIssue(issue);

		if (createdIssue != null) {
			logger.info("Issue created successfully with ID: {}", createdIssue.getIssueId());
			return ResponseEntity.status(HttpStatus.CREATED).body("Issue created successfully");
		}
		logger.error("Failed to create issue.");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to create issue");
	}

	//Fetching issues associated with projectId
	@GetMapping("${endpoint.issue.project}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId) {
		logger.info("Fetching issues for Project ID: {}", projectId);
		List<Issue> issues = issueService.getIssuesByProjectId(projectId);

		if (issues == null || issues.isEmpty()) {
			logger.warn("No issues found for Project ID: {}", projectId);
			return ResponseEntity.noContent().build();
		}
		logger.info("Retrieved {} issues for Project ID: {}", issues.size(), projectId);
		return ResponseEntity.ok(issues);
	}

	//Fetching issues associated with assigneeId
	@GetMapping("${endpoint.issue.assignee}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable int assigneeId) {
		logger.info("Fetching issues assigned to User ID: {}", assigneeId);
		List<Issue> issues = issueService.getIssuesByAssigneeId(assigneeId);

		if (issues == null || issues.isEmpty()) {
			logger.warn("No issues found for Assignee ID: {}", assigneeId);
			return ResponseEntity.noContent().build();
		}
		logger.info("Retrieved {} issues for Assignee ID: {}", issues.size(), assigneeId);
		return ResponseEntity.ok(issues);
	}

	//Fetching Issues associated with projectOwnerId
	@GetMapping("${endpoint.issue.owner}")
	public ResponseEntity<List<Issue>> getIssuesByProjectOwnerId(@PathVariable int ownerId) {
		logger.info("Fetching issues where Project Owner is: {}", ownerId);
		List<Issue> issues = issueService.getIssuesByProjectOwnerId(ownerId);

		if (issues == null || issues.isEmpty()) {
			logger.warn("No issues found for Project Owner ID: {}", ownerId);
			return ResponseEntity.noContent().build();
		}
		logger.info("Retrieved {} issues for Project Owner ID: {}", issues.size(), ownerId);
		return ResponseEntity.ok(issues);
	}

}
