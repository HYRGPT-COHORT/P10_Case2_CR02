package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectDto;
import com.deloitte.entity.Project;

public interface ProjectService {
	
	Project createProject(Project project);

	List<Project> getAllProjects();

	Project getProjectById(int projectId);

	Project updateProject(int projectId, ProjectDto ProjectDto);

	void deleteProjectById(int projectId);

	List<Project> getProjectsByOwnerId(int ownerId);
	
	List<Issue> getIssuesByProjectId(int projectId);

}
