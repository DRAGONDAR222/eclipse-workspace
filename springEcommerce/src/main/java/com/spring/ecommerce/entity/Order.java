package com.spring.ecommerce.entity;

import java.util.Date;
import java.util.List;

public class Order {

    private Integer id;
    private List<OrderItem> orderItemList;
    private Double totalAmount;
    private OrderStatus status;
    private Date createdAt;

    public Order(Integer id, List<OrderItem> orderItemList) {
        this.id = id;
        this.orderItemList = orderItemList;
        this.totalAmount = 0.0;
        this.orderItemList.forEach(item -> this.totalAmount += item.getUnitPrice() * item.getQuantity());
        this.status = OrderStatus.CREATED;
        this.createdAt = new Date();
    }

    public void add(OrderItem o) {
        this.orderItemList.add(o);
        this.totalAmount += o.getUnitPrice() * o.getQuantity();
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public List<OrderItem> getOrderItemList() {
        return orderItemList;
    }
    public void setOrderItemList(List<OrderItem> orderItemList) {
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
