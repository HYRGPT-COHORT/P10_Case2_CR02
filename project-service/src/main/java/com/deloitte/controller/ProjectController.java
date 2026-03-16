package com.deloitte.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.ResponseBody;
import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectDto;
import com.deloitte.entity.Project;
import com.deloitte.service.ProjectService;

@RestController
@RequestMapping("${endpoint.project.root}")
public class ProjectController {

	// 1. Initialize Logger
	private static final Logger logger = LoggerFactory.getLogger(ProjectController.class);

	@Autowired
	ProjectService projectService;
    
	//Details of all projects by projectID
	@GetMapping("${endpoint.project.id}")
	public ResponseEntity<ResponseBody> getProjectById(@PathVariable int projectId) {
		logger.info("Fetching project details for Project ID: {}", projectId);
		Project project = projectService.getProjectById(projectId);
		ResponseBody responseBody = new ResponseBody();
		responseBody.setProject(project);

		if (project != null) {
			logger.info("Project ID: {} found successfully", projectId);
			responseBody.setMessage("Project found");
			return ResponseEntity.ok(responseBody);
		}
		logger.warn("Project ID: {} not found in the system", projectId);
		responseBody.setMessage("Project not found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseBody);
	}

	
	//Updating the project by projectID
	@PutMapping("${endpoint.project.update}")
	public ResponseEntity<String> updateProject(@PathVariable int projectId, @RequestBody ProjectDto updateProjectDto) {
		logger.info("Request to update project ID: {}", projectId);
		Project updatedProject = projectService.updateProject(projectId, updateProjectDto);
		logger.info("Project ID: {} updated successfully", projectId);
		return ResponseEntity.ok("Project Updated Successfully");
	}
    
	
	//Deleting the project by projectId
	@DeleteMapping("${endpoint.project.delete}")
	public ResponseEntity<String> deleteById(@PathVariable int projectId) {
		logger.info("Attempting to delete project ID: {}", projectId);
		projectService.deleteProjectById(projectId);
		logger.info("Project ID: {} deleted successfully", projectId);
		return ResponseEntity.ok("Project deleted successfully");
	}
    
	
	//Details of all projects
	@GetMapping("")
	public ResponseEntity<List<Project>> getAllProjects() {
		logger.info("Fetching all projects");
		List<Project> projects = projectService.getAllProjects();

		if (projects == null || projects.isEmpty()) {
			logger.warn("No projects found in the database");
			return ResponseEntity.noContent().build();
		}
		logger.info("Successfully retrieved {} projects", projects.size());
		return ResponseEntity.ok(projects);
	}
    
	//Creating the new Project
	@PostMapping("")
	public ResponseEntity<String> createProject(@RequestBody Project project) {
		logger.info("Creating a new project with name: {}", project.getProjectName());
		Project createdProject = projectService.createProject(project);

		if (createdProject != null) {
			logger.info("Project created successfully with ID: {}", createdProject.getProjectId());
			return ResponseEntity.status(HttpStatus.CREATED).body("Project created successfully");
		}
		logger.error("Failed to create project");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to create project.");
	}
    
	
	//Fetching projects by ProjectOwnerId
	@GetMapping("${endpoint.project.owner}")
	public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable int ownerId) {
		logger.info("Fetching projects for Owner ID: {}", ownerId);
		List<Project> projects = projectService.getProjectsByOwnerId(ownerId);

		if (projects == null || projects.isEmpty()) {
			logger.warn("No projects found for Owner ID: {}", ownerId);
			return ResponseEntity.noContent().build();
		}
		logger.info("Found {} projects for Owner ID: {}", projects.size(), ownerId);
		return ResponseEntity.ok(projects);
	}
    
	//fetching all the issues associated with particular projectId
	@GetMapping("${endpoint.project.issues}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId) {
		logger.info("Fetching issues for Project ID: {}", projectId);
		List<Issue> issues = projectService.getIssuesByProjectId(projectId);
		if (issues == null || issues.isEmpty()) {
			logger.warn("No issues found associated with Project ID: {}", projectId);
			return ResponseEntity.noContent().build();
		}
		logger.info("Retrieved {} issues for Project ID: {}", issues.size(), projectId);
		return ResponseEntity.ok(issues);
	}

}
