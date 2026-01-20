package com.productservice.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.productservice.demo.entity.Product;
import com.productservice.demo.repository.ProductRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository repository;
	
	public Product addProduct(Product p) {
		return repository.save(p);
	}
	
	public Optional<Product> getProductById(Long id){
		return repository.findById(id);
	}
}
