package com.orderservice.demo.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.orderservice.demo.dto.UserDto;

@Component
@FeignClient(name = "user-service")
public interface UserService {
	
	@GetMapping("/user/get/{id}")
	UserDto getUser(@PathVariable Long id);
	
}
