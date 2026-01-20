package com.orderservice.demo.exception;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.orderservice.demo.dto.exception.ErrorResponseDto;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(UserServiceDownException.class)
	@ResponseStatus(code = HttpStatus.SERVICE_UNAVAILABLE)
	public ErrorResponseDto UserServiceDownException(UserServiceDownException ex, HttpServletRequest http) {
		ErrorResponseDto dto = new ErrorResponseDto();
		dto.setCode(503);
		dto.setMessage(ex.getMessage());
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm-dd HH:MM:SSS");
		dto.setTimeStamp(LocalDateTime.now().toString());
		dto.setPath(http.getRequestURI());
		return dto;
	}
	
	@ExceptionHandler(ProductServiceDownException.class)
	@ResponseStatus(code = HttpStatus.SERVICE_UNAVAILABLE)
	public ErrorResponseDto ProductServiceDownException(ProductServiceDownException ex, HttpServletRequest http) {
		ErrorResponseDto dto = new ErrorResponseDto();
		dto.setCode(503);
		dto.setMessage(ex.getMessage());
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-mm-dd HH:MM:SSS");
		dto.setTimeStamp(LocalDateTime.now().toString());
		dto.setPath(http.getRequestURI());
		return dto;
	}
}
