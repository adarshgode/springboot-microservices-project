package com.orderservice.demo.exception;

public class UserServiceDownException extends RuntimeException{
	public UserServiceDownException() {
		super("User Service Down !");
	}
	public UserServiceDownException(String s) {
		super(s);
	}
}
