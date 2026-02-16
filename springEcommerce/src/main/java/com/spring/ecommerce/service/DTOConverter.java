package com.spring.ecommerce.service;

import java.util.ArrayList;
import java.util.List;

import com.spring.ecommerce.entity.Product;
import com.spring.ecommerce.entity.ProductDTO;
import com.spring.ecommerce.entity.Order;
import com.spring.ecommerce.entity.OrderDTO;
import com.spring.ecommerce.entity.OrderItem;
import com.spring.ecommerce.entity.OrderItemDTO;
import com.spring.ecommerce.entity.OrderResponseDTO;

public class DTOConverter {

    public static Product daDtoAEntity(ProductDTO dto) {
        return new Product(dto.getId(), dto.getName(), dto.getPrice(), dto.getStock());
    }

    public static ProductDTO daEntityADto(Product product) {
        return new ProductDTO(product.getId(), product.getName(), product.getPrice(), product.getStock());
    }

    public static OrderItem daDtoAEntity(OrderItemDTO dto) {
        return new OrderItem(dto.getProductid(), dto.getQuantity(), dto.getUnitPrice());
    }

    public static OrderItemDTO daEntityADto(OrderItem item) {
        return new OrderItemDTO(item.getProductid(), item.getQuantity(), item.getUnitPrice());
    }

    public static Order daDtoAEntity(OrderDTO dto) {
        List<OrderItem> items = new ArrayList<>();
        if (dto.getOrderItemList() != null) {
            dto.getOrderItemList().forEach(itemDto -> items.add(daDtoAEntity(itemDto)));
        }
        return new Order(dto.getId(), items);
    }

    public static OrderDTO daEntityADto(Order order) {
        List<OrderItemDTO> itemsDto = new ArrayList<>();
        if (order.getOrderItemList() != null) {
            order.getOrderItemList().forEach(item -> itemsDto.add(daEntityADto(item)));
        }
        return new OrderDTO(order.getId(), itemsDto);
    }
    
    public static OrderResponseDTO daEntityAResponseDto(Order order) {
        List<OrderItemDTO> itemsDto = new ArrayList<>();
        if (order.getOrderItemList() != null) {
            order.getOrderItemList().forEach(item -> itemsDto.add(daEntityADto(item)));
        }
        return new OrderResponseDTO(order.getId(), itemsDto, order.getStatus());
    }
}
