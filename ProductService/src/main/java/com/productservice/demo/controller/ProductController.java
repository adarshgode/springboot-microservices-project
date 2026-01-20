package com.productservice.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.productservice.demo.entity.Product;
import com.productservice.demo.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController {
	@Autowired
	private ProductService service;
	@PostMapping("/save")
	public ResponseEntity<Product> saveProduct(@RequestBody Product p) {
		return ResponseEntity.ok(service.addProduct(p));
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<Optional<Product>> getProductById(@PathVariable Long id){
		return ResponseEntity.ok(service.getProductById(id));
	}
}
