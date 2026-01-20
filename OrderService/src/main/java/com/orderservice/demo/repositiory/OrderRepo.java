package com.orderservice.demo.repositiory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.orderservice.demo.entity.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order, Integer>{

	
}
