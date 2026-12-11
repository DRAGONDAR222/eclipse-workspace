package com.spring.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.ecommerce.dao.InterfaceOrderDAO;
import com.spring.ecommerce.dao.InterfaceProductDAO;
import com.spring.ecommerce.entity.ItemRequest;
import com.spring.ecommerce.entity.Order;
import com.spring.ecommerce.entity.OrderCreateRequestDTO;
import com.spring.ecommerce.entity.OrderItem;
import com.spring.ecommerce.entity.OrderStatus;
import com.spring.ecommerce.entity.Product;
import com.spring.ecommerce.exception.InsufficientStockException;
import com.spring.ecommerce.exception.InvalidOrderStateException;
import com.spring.ecommerce.exception.OrderNotFoundException;
import com.spring.ecommerce.exception.ProductNotFoundException;

@Service
public class OrderService implements InterfaceOrderService {
	@Autowired
	private InterfaceProductDAO prodDao;
	@Autowired
	private InterfaceOrderDAO ordDao;
	
	@Override
	public Order create(OrderCreateRequestDTO dto) {
	    List<OrderItem> items = new ArrayList<>();
	    for (ItemRequest item : dto.getItems()) {
	        Product p = prodDao.findById(item.getProductId());
	        if (p == null) throw new ProductNotFoundException("Product ID: " + item.getProductId() + " not found");
	        if (item.getQuantity() > p.getStock())
	            throw new InsufficientStockException("Product ID: " + item.getProductId() + " not enough in stock");
	        items.add(new OrderItem(p.getId(), item.getQuantity(), p.getPrice()));
	    }
	    Order order = new Order(null, items);
	    ordDao.save(order);
	    return order;
	}

	@Override
	public void confirmOrder(Integer orderId) {
	    Order order = ordDao.findById(orderId);
	    if (order == null) throw new OrderNotFoundException("Order ID " + orderId + " not found");
	    if (!order.getStatus().equals(OrderStatus.CREATED))
	        throw new InvalidOrderStateException("Order must be in CREATED state to confirm");

	    for (OrderItem item : order.getOrderItemList()) {
	        Product p = prodDao.findById(item.getProductid());
	        if (p == null) throw new ProductNotFoundException("Product ID " + item.getProductid() + " not found");
	        if (item.getQuantity() > p.getStock())
	            throw new InsufficientStockException("Product ID " + item.getProductid() + " not enough in stock");

	        p.setStock(p.getStock() - item.getQuantity());
	        prodDao.update(p);
	    }

	    order.setStatus(OrderStatus.CONFIRMED);
	    ordDao.update(order);
	}


	@Override
	public void shipOrder(Integer orderId) {
	    Order order = ordDao.findById(orderId);
	    if (order == null) throw new OrderNotFoundException("Order ID " + orderId + " not found");
	    if (!order.getStatus().equals(OrderStatus.CONFIRMED))
	        throw new InvalidOrderStateException("Order must be in CONFIRMED state to ship");

	    order.setStatus(OrderStatus.SHIPPED);
	    ordDao.update(order);
	}
	
	@Override
	public void deliverOrder(Integer orderId) {
	    Order order = ordDao.findById(orderId);
	    if (order == null) throw new OrderNotFoundException("Order ID " + orderId + " not found");
	    if (!order.getStatus().equals(OrderStatus.SHIPPED))
	        throw new InvalidOrderStateException("Order must be in SHIPPED state to deliver");

	    order.setStatus(OrderStatus.DELIVERED);
	    ordDao.update(order);
	}

	@Override
	public void cancelOrder(Integer orderId) {
	    Order order = ordDao.findById(orderId);
	    if (order == null) throw new OrderNotFoundException("Order ID " + orderId + " not found");

	    switch (order.getStatus()) {
	        case SHIPPED:
	            throw new InvalidOrderStateException("Cannot cancel a shipped order");

	        case CONFIRMED:
	            order.getOrderItemList().forEach(item ->
	                prodDao.incrementStock(item.getProductid(), item.getQuantity()));
	            order.setStatus(OrderStatus.CANCELLED);
	            break;

	        case CREATED:
	            order.setStatus(OrderStatus.CANCELLED);
	            break;

	        default:
	            throw new InvalidOrderStateException("Cannot cancel order in status: " + order.getStatus());
	    }

	    ordDao.update(order);
	}

	@Override
	public Order getOrderById(Integer orderId) {
	    Order order = ordDao.findById(orderId);
	    if (order == null) throw new OrderNotFoundException("Order ID " + orderId + " not found");
	    return order;
	}

	@Override
	public List<Order> getOrdersByStatus(OrderStatus status) {
	    return ordDao.findByStatus(status);
	}


	
	
}

//OrderService
//├─ create(OrderCreateRequestDTO dto) → usa ProductDAO + OrderDAO
//├─ confirmOrder(Integer id)         → usa ProductDAO + OrderDAO
//├─ shipOrder(Integer id)            → usa OrderDAO
//├─ deliverOrder(Integer id)         → usa OrderDAO
//├─ cancelOrder(Integer id)          → usa ProductDAO + OrderDAO
//├─ getOrderById(Integer id)         → usa OrderDAO
//├─ getOrdersByStatus(OrderStatus s) → usa OrderDAO
