package com.spring.ecommerce.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.ecommerce.entity.Product;
import com.spring.ecommerce.entity.ProductDTO;
import com.spring.ecommerce.service.DTOConverter;
import com.spring.ecommerce.service.InterfaceProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private InterfaceProductService productService;

    @GetMapping
    public List<ProductDTO> getAll() {
        return productService.getAll()
                .stream()
                .map(DTOConverter::daEntityADto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(DTOConverter.daEntityADto(productService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ProductDTO> create(@RequestBody ProductDTO dto) {
        Product product = productService.registra(DTOConverter.daDtoAEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(DTOConverter.daEntityADto(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
