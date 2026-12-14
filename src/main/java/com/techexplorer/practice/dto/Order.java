package com.techexplorer.practice.dto;

import java.util.Objects;

public class Order {

	private Long id;
	private String productName;
	private String category;
	private Double price;
	private Integer quantity;

	public Order() {
	}

	public Order(Long id, String productName, String category, Double price, Integer quantity) {
		this.id = id;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.quantity = quantity;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	@Override
	public int hashCode() {
		return Objects.hash(category, id, price, productName, quantity);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Order other = (Order) obj;
		return Objects.equals(category, other.category) && Objects.equals(id, other.id)
				&& Objects.equals(price, other.price) && Objects.equals(productName, other.productName)
				&& Objects.equals(quantity, other.quantity);
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", productName=" + productName + ", category=" + category + ", price=" + price
				+ ", quantity=" + quantity + "]";
	}

}
