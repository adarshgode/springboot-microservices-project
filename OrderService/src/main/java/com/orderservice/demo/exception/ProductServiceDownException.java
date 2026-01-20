package com.orderservice.demo.exception;

public class ProductServiceDownException extends RuntimeException{
	public ProductServiceDownException() {
		super("Product Service Down !");
	}
	public ProductServiceDownException(String s) {
		super(s);
	}
}
