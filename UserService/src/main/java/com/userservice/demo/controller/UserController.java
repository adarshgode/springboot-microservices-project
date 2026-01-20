package com.userservice.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userservice.demo.entity.User;
import com.userservice.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService service;
	
	@PostMapping("/add")
	public ResponseEntity<User> addUser(@RequestBody User user){
		return ResponseEntity.ok(service.addUser(user));
	}
	
	// http://localhost:8081/user/get/1
	@GetMapping("/get/{id}")
	public ResponseEntity<Optional<User>> getUser(@PathVariable Long id){
		return ResponseEntity.ok(service.getUserById(id));
	}
}
