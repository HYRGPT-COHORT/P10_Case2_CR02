package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.dto.ProjectDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.InvalidDateRangeException;
import com.deloitte.exception.ResourceNotFoundException;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;
	
	@Autowired
	IssueFeign issueFeign;

	@Override
	public Project createProject(Project project) {
		if (project.getEndDate().isBefore(project.getStartDate())) {
            throw new InvalidDateRangeException("End date (" + project.getEndDate() + 
                ") cannot be before start date (" + project.getStartDate() + ")");
        }
		return projectRepository.save(project);
	}

	@Override
	public List<Project> getAllProjects() {

		return projectRepository.findAll();
	}

	@Override
	public Project getProjectById(int projectId) {

		return projectRepository.findById(projectId).orElse(null);
	}

	@Override
	public Project updateProject(int projectId, ProjectDto projectDto) {

		Project existingProject = projectRepository.findById(projectId).orElse(null);

		if (existingProject == null) {
			throw new ResourceNotFoundException("Project not found with id: " + projectId);
		}

		// Update existing project with new data
		existingProject.setProjectName(projectDto.getProjectName());
		existingProject.setProjectOwnerId(projectDto.getProjectOwnerId());
		existingProject.setStartDate(projectDto.getStartDate());
		existingProject.setEndDate(projectDto.getEndDate());
        
		if (existingProject.getEndDate().isBefore(existingProject.getStartDate())) {
            throw new InvalidDateRangeException("End date (" + existingProject.getEndDate() + 
                ") cannot be before start date (" + existingProject.getStartDate() + ")");
        }
		
		// Save and return updated project
		return projectRepository.save(existingProject);
	}

	@Override
	public void deleteProjectById(int projectId) {
		Project existingProject = projectRepository.findById(projectId).orElse(null);

		if (existingProject == null) {
			throw new ResourceNotFoundException("Project not found with id: " + projectId);
		}

		projectRepository.deleteById(projectId);
	}

	@Override
	public List<Project> getProjectsByOwnerId(int ownerId) {

		return projectRepository.findByProjectOwnerId(ownerId);
	}

	@Override
	public List<Issue> getIssuesByProjectId(int projectId) {
		
		return issueFeign.getIssuesByProjectId(projectId);
	}

}
