package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.Issue;
import com.deloitte.entity.User;

public interface UserService {

	User signUp(User user);

	List<User> getAllUsers();

	User getUserById(int userId);

	User findByEmailAndPassword(String email, String password);
	
	List<Issue> getIssuesByUserId(int userId);

}
