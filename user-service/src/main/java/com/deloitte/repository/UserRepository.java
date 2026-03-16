package com.deloitte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	User findByEmailAndPassword(String email, String Password);
	User findByEmail(String email);

}
