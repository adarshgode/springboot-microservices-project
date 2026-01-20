package com.userservice.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.userservice.demo.entity.User;
import com.userservice.demo.repository.UserRespository;

@Service
public class UserService {
	@Autowired
	private UserRespository repository;
	
	public User addUser(User user) {
		return repository.save(user);
	}
	
	public Optional<User> getUserById(Long id) {
		return repository.findById(id);
	}
}
