package com.spring.ecommerce.service;

import java.util.List;

import com.spring.ecommerce.entity.Product;

public interface InterfaceProductService {

    public abstract Product registra(Product product);

    public abstract Product getById(Integer id);

    public abstract List<Product> getAll();

    public abstract Product delete(Integer id);
}
