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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.Issue;
import com.deloitte.dto.LogInDto;
import com.deloitte.dto.ResponseBody;
import com.deloitte.entity.User;
import com.deloitte.service.UserService;

@RestController
@RequestMapping("${endpoint.user.root}")
public class UserController {

	@Autowired
	UserService userService;

	// 1. Initialize the Logger
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    
	//Fetching all user details
	@GetMapping("")
	public ResponseEntity<List<User>> getAllUsers() {
		logger.info("Fetching all users from the database");
		List<User> users = userService.getAllUsers();
		if (users == null || users.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		logger.info("Successfully retrieved {} users", users.size());
		return ResponseEntity.ok(users);
	}
    
	//Processing the new user signup
	@PostMapping("")
	public ResponseEntity<String> signUp(@RequestBody User user) {
		logger.info("Sign-up request received for email: {}", user.getEmail());
		User createdUser = userService.signUp(user);

		if (createdUser != null) {
			logger.info("User created successfully with ID: {}", createdUser.getUserId());
			return ResponseEntity.status(HttpStatus.CREATED).body("User Created Successfully");
		}
		logger.warn("User creation failed for email: {}", user.getEmail());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not created. Please Try Again");
	}
	
    //Processing user Login
	@PostMapping("${endpoint.user.login}")
	public ResponseEntity<String> logIn(@RequestBody LogInDto logInDto) {
		logger.info("Login attempt for email: {}", logInDto.getEmail());
		User user = userService.findByEmailAndPassword(logInDto.getEmail(), logInDto.getPassword());

		if (user != null) {
			logger.info("Login successful for user: {}", logInDto.getEmail());
			return ResponseEntity.ok("Login Successful");
		}
		logger.warn("Login failed: Invalid credentials for email: {}", logInDto.getEmail());
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials. Please Try Again");
	}
    
	//details of user by userId
	@GetMapping("${endpoint.user.id}")
	public ResponseEntity<ResponseBody> getUserById(@PathVariable int userId) {
		logger.info("Searching for user with ID: {}", userId);
		User user = userService.getUserById(userId);
		ResponseBody responseBody = new ResponseBody();
		responseBody.setUser(user);
		if (responseBody.getUser() != null) {
			logger.info("User with ID: {} found", userId);
			responseBody.setMessage("User Found");
			return ResponseEntity.ok(responseBody);
		}
		responseBody.setMessage("User Not Found");
		logger.warn("User with ID: {} was not found in the system", userId);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseBody);

	}
    
	//Fetching Issues associated with particular userId
	@GetMapping("${endpoint.user.issues}")
	public ResponseEntity<List<Issue>> getIssuesByUserId(@PathVariable int userId) {
		logger.info("Fetching issues associated with User ID: {}", userId);
		List<Issue> issues = userService.getIssuesByUserId(userId);
		if (issues == null || issues.isEmpty()) {
			logger.warn("No issues found for User ID: {}", userId);
			return ResponseEntity.noContent().build();
		}
		logger.info("Successfully retrieved {} issues for User ID: {}", issues.size(), userId);
		return ResponseEntity.ok(issues);
	}

}
