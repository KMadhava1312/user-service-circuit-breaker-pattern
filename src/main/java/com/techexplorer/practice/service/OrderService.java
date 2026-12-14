package com.techexplorer.practice.service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.techexplorer.practice.client.CatalogClient;
import com.techexplorer.practice.dto.Order;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import reactor.core.publisher.Mono;

@Service
public class OrderService {

	private final CatalogClient catalogClient;

	public OrderService(CatalogClient catalogClient) {
		this.catalogClient = catalogClient;
	}

	//@CircuitBreaker(name = "catalogService", fallbackMethod = "getAllOrdersFallback")
	@Retry(name = "catalogService", fallbackMethod = "getAllOrdersFallback")
	public Mono<List<Order>> getAllOrders() {
		return catalogClient.getAllOrders();
	}

	public Mono<List<Order>> getAllOrdersFallback(Throwable e) {

		System.out.println("Catalog Service unavailable: " + e.getMessage());

		List<Order> dummyOrders = Stream.of(new Order(119L, "LED TV", "Electronics", 45000.0, 1),
				new Order(345L, "Headset", "Electronics", 7000.0, 2),
				new Order(475L, "Sound Bar", "Electronics", 13000.0, 1),
				new Order(574L, "Puma Shoes", "Footwear", 4600.0, 1),
				new Order(678L, "Vegetable Chopper", "Kitchen", 999.0, 1),
				new Order(532L, "Oven Gloves", "Kitchen", 745.0, 2)).collect(Collectors.toList());

		return Mono.just(dummyOrders);
	}
}
