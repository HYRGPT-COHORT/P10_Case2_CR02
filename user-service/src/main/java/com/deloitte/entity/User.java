package com.deloitte.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.TableGenerator;


@Entity
public class User {
	
    @Id
    @TableGenerator(name="user_gen", initialValue = 100,allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.TABLE,generator = "user_gen") 
    @Column(name = "user_id")
    private int userId;
    
    
    @Column(nullable = false)
    private byte role;   //0 for projectOwner and 1 for Assignee
    
    
    @Column(nullable = false, length = 255)
    private String name;
    
    
   
    @Column(nullable = false,unique = true, length = 255)
    private String email;
    
    
    @Column(nullable = false, length = 255)
    private String password;
    
    
    @Column(nullable = false, length = 255)
    private String profile;


	public int getUserId() {
		return userId;
	}


	public void setUserId(int userId) {
		this.userId = userId;
	}


	public byte getRole() {
		return role;
	}


	public void setRole(byte role) {
		this.role = role;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getProfile() {
		return profile;
	}


	public void setProfile(String profile) {
		this.profile = profile;
	}
    
    
}


	