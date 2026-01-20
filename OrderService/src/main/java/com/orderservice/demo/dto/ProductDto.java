package com.orderservice.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto{

	private Long productId;

	private String productName;
	private Double price;
	private Integer quantity;
	private String category;
	private Integer discount;
}
