package com.orderservice.demo.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.orderservice.demo.entity.Order;
import com.orderservice.demo.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	OrderService orderService;
	@PostMapping("/place")
	public Object placeOrder(@RequestBody Order order) {
		return orderService.placeOrder(order);

	}

	@GetMapping("/get/{id}")
	public Object getOrderDetails(@PathVariable int id) {
		return orderService.getOrderDetails(id);
	}
	@GetMapping("/get")
	public List<Order> getAllOrderDetails() {
		return orderService.getAllOrderDetails();
	}

}
