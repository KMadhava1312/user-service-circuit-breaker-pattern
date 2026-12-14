package com.techexplorer.practice.client;

import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.techexplorer.practice.dto.Order;

import reactor.core.publisher.Mono;

@Component
public class CatalogClient {

	private final WebClient webClient;

	public CatalogClient(WebClient catalogWebClient) {
		this.webClient = catalogWebClient;
	}

	public Mono<List<Order>> getAllOrders() {
		return webClient.get().uri("/orders").retrieve().bodyToFlux(Order.class).collectList();
	}

	public Mono<List<Order>> getOrdersByCategory(String category) {
		return webClient.get()
				.uri("/orders/category/{category}", category)
				.retrieve()
				.bodyToFlux(Order.class)
				.collectList();
	}
}
