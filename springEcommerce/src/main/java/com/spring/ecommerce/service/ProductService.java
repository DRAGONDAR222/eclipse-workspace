package com.spring.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.ecommerce.dao.InterfaceProductDAO;
import com.spring.ecommerce.entity.Product;
import com.spring.ecommerce.exception.ProductNotFoundException;

@Service
public class ProductService implements InterfaceProductService {

    @Autowired
    private InterfaceProductDAO prodDao;

    @Override
    public Product registra(Product product) {
        return prodDao.insert(product);
    }

    @Override
    public Product getById(Integer id) {
        Product product = prodDao.findById(id);
        if (product == null) throw new ProductNotFoundException("Product ID " + id + " not found");
        return product;
    }

    @Override
    public List<Product> getAll() {
        return prodDao.findAll();
    }

    @Override
    public Product delete(Integer id) {
        getById(id);
        return prodDao.delete(id);
    }
}
