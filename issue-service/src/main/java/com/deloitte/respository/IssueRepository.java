package com.deloitte.respository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer>{
	
    List<Issue> findByAssigneeId(int assigneeId);
    List<Issue> findByProjectId(int projectId);
    List<Issue> findByCreatedBy(int createdBy);

	

}
