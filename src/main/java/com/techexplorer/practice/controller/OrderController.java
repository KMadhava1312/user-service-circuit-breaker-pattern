package com.techexplorer.practice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techexplorer.practice.dto.Order;
import com.techexplorer.practice.service.OrderService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}

	// Get all orders
	@GetMapping
	public Mono<List<Order>> getAllOrders() {
		return orderService.getAllOrders();
	}
}
