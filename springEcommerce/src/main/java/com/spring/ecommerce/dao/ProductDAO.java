package com.spring.ecommerce.dao;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.spring.ecommerce.entity.Product;
import com.spring.ecommerce.exception.DuplicateProductException;
import com.spring.ecommerce.exception.InvalidProductException;

@Repository
public class ProductDAO implements InterfaceProductDAO {

    private Map<Integer, Product> products = new HashMap<>();

    public ProductDAO() {

        products.put(0, new Product(0, "Laptop", 1200.0, 10));
        products.put(1, new Product(1, "Mouse", 25.0, 10));
        products.put(2, new Product(2, "Tastiera", 80.0, 10));
        products.put(3, new Product(3, "Monitor", 300.0, 10));
    }

    @Override
    public Product findById(Integer id) {
        return products.get(id);
    }

    @Override
    public Product insert(Product product) {
        if (product == null) throw new InvalidProductException("Product cannot be null");
        if (product.getId() == null) throw new InvalidProductException("Product ID cannot be null");
        if (products.containsKey(product.getId()))
            throw new DuplicateProductException("Product ID " + product.getId() + " already exists");
        products.put(product.getId(), product);
        return product;
    }

    @Override
    public Product delete(Integer id) {
        return products.remove(id);
    }

    @Override
    public void update(Product product) {
        products.put(product.getId(), product);
    }

    @Override
    public void incrementStock(Integer idProdotto, int quantity) {
        Product p = products.get(idProdotto);
        if (p != null) {
            p.setStock(p.getStock() + quantity);
            update(p);
        }
    }

    @Override
    public Integer getStock(Integer idProdotto) {
        Product p = products.get(idProdotto);
        return (p != null) ? p.getStock() : 0;
    }

    @Override
    public Integer getTotaleStock() {
        return products.values().stream()
                       .map(Product::getStock)
                       .reduce(0, Integer::sum);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }
}
