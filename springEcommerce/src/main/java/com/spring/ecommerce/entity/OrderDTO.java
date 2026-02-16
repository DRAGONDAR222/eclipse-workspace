package com.spring.ecommerce.entity;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrderDTO {

	private Integer id;
	private List<OrderItemDTO> orderItemList;
	private Double totalAmount;
	private OrderStatus status;
	private Date createdAt;
	public OrderDTO(Integer id, List<OrderItemDTO> orderItemList) {
	    super();
	    this.id = id;
	    this.orderItemList = orderItemList;
	    this.totalAmount = 0.0;
	    this.orderItemList.forEach(item -> this.totalAmount += item.getUnitPrice() * item.getQuantity());
	    this.status = OrderStatus.CREATED;
	    this.createdAt = new Date();
	}

	public OrderDTO(Integer id) {
	    super();
	    this.id = id;
	    this.orderItemList = new ArrayList<>();
	    this.totalAmount = 0.0;
	    this.status = OrderStatus.CREATED;
	    this.createdAt = new Date();
	}

	public OrderDTO() {
		// TODO Auto-generated constructor stub
	}
	
	public void add(OrderItemDTO o) {
	    this.orderItemList.add(o);
	    this.totalAmount += o.getUnitPrice() * o.getQuantity();
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public List<OrderItemDTO> getOrderItemList() {
		return orderItemList;
	}
	public void setOrderItemList(List<OrderItemDTO> orderItemList) {
		this.orderItemList = orderItemList;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public Date getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
}
