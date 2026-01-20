package com.orderservice.demo.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.orderservice.demo.dto.ProductDto;

@FeignClient(name = "product-service")
public interface ProductService {
	@GetMapping("/product/get/{id}")
	public ProductDto getProduct(@PathVariable Long id) ;
}
