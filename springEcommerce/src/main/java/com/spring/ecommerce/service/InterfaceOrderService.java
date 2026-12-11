package com.spring.ecommerce.service;

import java.util.List;

import com.spring.ecommerce.entity.Order;
import com.spring.ecommerce.entity.OrderCreateRequestDTO;
import com.spring.ecommerce.entity.OrderStatus;


public interface InterfaceOrderService {
	

	public abstract Order create(OrderCreateRequestDTO dto);
	
	
	public abstract void confirmOrder(Integer orderId);
	

	public abstract void shipOrder(Integer orderId);
	
	
	public abstract void deliverOrder(Integer orderId);
	

	public abstract void cancelOrder(Integer orderId);
	

	public abstract Order getOrderById(Integer orderId);
	

	public abstract List<Order> getOrdersByStatus(OrderStatus status);

}
