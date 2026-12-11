package com.spring.ecommerce.entity;

import java.util.Date;
import java.util.List;

public class OrderResponseDTO {

    private Integer id;
    private List<OrderItemDTO> items;
    private Double totalAmount;
    private OrderStatus status;
    private Date createdAt;

    public OrderResponseDTO(Integer id, List<OrderItemDTO> items, Double totalAmount, OrderStatus status, Date createdAt) {
        this.id = id;
        this.items = items;
        this.totalAmount = totalAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }
    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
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
