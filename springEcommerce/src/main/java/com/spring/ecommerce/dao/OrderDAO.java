package com.spring.ecommerce.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.ecommerce.entity.Order;
import com.spring.ecommerce.entity.OrderStatus;

@Repository
public class OrderDAO implements InterfaceOrderDAO{

    private Map<Integer, Order> orders = new HashMap<>();
    private int currentId = 1;

    @Override
    public Order save(Order order) {
        order.setId(currentId++);
        orders.put(order.getId(), order);
        return order;
    }

    @Override
    public Order findById(Integer id) {
        return orders.get(id);
    }

    @Override
    public void update(Order order) {
        orders.put(order.getId(), order);
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public List<Order> findByStatus(OrderStatus status) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders.values()) {
            if (o.getStatus() == status) {
                result.add(o);
            }
        }
        return result;
    }
}
