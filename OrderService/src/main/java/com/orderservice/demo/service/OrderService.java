package com.orderservice.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orderservice.demo.dto.ProductDto;
import com.orderservice.demo.dto.UserDto;
import com.orderservice.demo.entity.Order;
import com.orderservice.demo.exception.ProductServiceDownException;
import com.orderservice.demo.exception.UserServiceDownException;
import com.orderservice.demo.repositiory.OrderRepo;

@Service
public class OrderService {

	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private UserService userService;
	
	@Autowired 
	private ProductService productService;

	public Object placeOrder(Order order) {

		UserDto user = null;
		try {
			user= userService.getUser(order.getUserId());
		} catch (Exception e) {
			throw new UserServiceDownException();
		}

		if (user != null) {
			// check product is exist or not
			ProductDto product = null;
			
			try {
				product = productService.getProduct(order.getProductId());
			} catch (Exception e) {
				throw new ProductServiceDownException();
			}

			if (product != null) {

				// check for product qty

				if (order.getOrderQty() <= product.getQuantity()) {
					// calculate total amount (consider discount %)

					double discountAmount = product.getPrice() * product.getDiscount() / 100;
					double totalAmount = product.getPrice() - discountAmount;

					order.setTotalAmount(totalAmount * product.getQuantity());
					order.setOrderDate(LocalDate.now().toString());

					orderRepo.save(order);
				} else {
					return "Out of stock";
				}

			} else {
				return "product not found";
			}

		} else {
			return "User not found";
		}
		return order;

	}
	
	public Object getOrderDetails(int id) {
		return orderRepo.findById(id);
	}

	public List<Order> getAllOrderDetails() {
		// TODO Auto-generated method stub
		return orderRepo.findAll();
	}


}
