package com.spring.ecommerce.dao;

import java.util.List;

import com.spring.ecommerce.entity.Order;
import com.spring.ecommerce.entity.OrderStatus;

public interface InterfaceOrderDAO {

    public  abstract Order save(Order order);

    public abstract Order findById(Integer id);

    public abstract void update(Order order);
   

    public abstract List<Order> findAll();
    

    public abstract List<Order> findByStatus(OrderStatus status);
}
