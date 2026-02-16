package com.spring.ecommerce.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.ecommerce.entity.*;
import com.spring.ecommerce.service.DTOConverter;
import com.spring.ecommerce.service.InterfaceOrderService;
import com.spring.ecommerce.service.OrderService;

@RestController
@RequestMapping("/orders")
public class EcommerceController {

    private final OrderService orderService_1;

    @Autowired
    private InterfaceOrderService orderService;

    EcommerceController(OrderService orderService_1) {
        this.orderService_1 = orderService_1;
    }

    @PostMapping(path = "/create",consumes = "application/json", produces = "application/json")
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderDTO orderDto) {
    	System.out.println("ciao");
        Order order = DTOConverter.daDtoAEntity(orderDto);
        orderService.create(order);
        return new ResponseEntity<>(DTOConverter.daEntityAResponseDto(order), HttpStatus.CREATED);
    }


    @PatchMapping("/{id}/confirm")
    public ResponseEntity<OrderResponseDTO> confirmOrder(@PathVariable Integer id) {
        orderService.confirmOrder(id);
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(DTOConverter.daEntityAResponseDto(order));
    }


    @PatchMapping("/{id}/ship")
    public ResponseEntity<OrderResponseDTO> shipOrder(@PathVariable Integer id) {
        orderService.shipOrder(id);
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(DTOConverter.daEntityAResponseDto(order));
    }


    @PatchMapping("/{id}/deliver")
    public ResponseEntity<OrderResponseDTO> deliverOrder(@PathVariable Integer id) {
        orderService.deliverOrder(id);
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(DTOConverter.daEntityAResponseDto(order));
    }


    @DeleteMapping("/{id}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(@PathVariable Integer id) {
        orderService.cancelOrder(id);
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(DTOConverter.daEntityAResponseDto(order));
    }


    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Integer id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(DTOConverter.daEntityAResponseDto(order));
    }

    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponseDTO>> getOrdersByStatus(@PathVariable OrderStatus status) {
        List<OrderResponseDTO> list = orderService.getOrdersByStatus(status)
                .stream()
                .map(DTOConverter::daEntityAResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}

