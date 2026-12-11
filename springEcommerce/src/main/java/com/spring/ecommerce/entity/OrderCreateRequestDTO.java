package com.spring.ecommerce.entity;

import java.util.List;

public class OrderCreateRequestDTO {

	private List<ItemRequest> items;

	public OrderCreateRequestDTO() {
	}

	public OrderCreateRequestDTO(List<ItemRequest> items) {
		this.items = items;
	}

	public List<ItemRequest> getItems() {
		return items;
	}

	public void setItems(List<ItemRequest> items) {
		this.items = items;
	}
}
