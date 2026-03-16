package com.deloitte.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.client.IssueFeign;
import com.deloitte.dto.Issue;
import com.deloitte.entity.User;
import com.deloitte.exception.EmailAlreadyExistsException;
import com.deloitte.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	IssueFeign issueFeign;

	@Override
	public User signUp(User user) {
		
		User existingUser = userRepository.findByEmail(user.getEmail());
		if(existingUser!=null) {
			throw new EmailAlreadyExistsException("Email Already Exists. Please use a different email.");
		}
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		
		return userRepository.findAll();
	}

	@Override
	public User getUserById(int userId) {
		
		return userRepository.findById(userId).orElse(null);
	}

	@Override
	public User findByEmailAndPassword(String email, String password) {
		
		return userRepository.findByEmailAndPassword(email, password);
	}

	@Override
	public List<Issue> getIssuesByUserId(int userId) {
		
		return issueFeign.getIssuesByAssigneeId(userId);
	}

}
