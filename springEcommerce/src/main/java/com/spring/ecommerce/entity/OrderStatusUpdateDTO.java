package com.spring.ecommerce.entity;

public class OrderStatusUpdateDTO {
	private OrderStatus status;

	public OrderStatusUpdateDTO(OrderStatus status) {
		super();
		this.status = status;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}
}
