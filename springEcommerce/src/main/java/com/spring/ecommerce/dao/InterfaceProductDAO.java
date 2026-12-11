package com.spring.ecommerce.dao;

import java.util.List;

import com.spring.ecommerce.entity.Product;

public interface InterfaceProductDAO {
	
	   public abstract Product findById(Integer id);


	    public abstract Product insert(Product product);


	    public abstract Product delete(Integer id);


	    public abstract void update(Product product);


	    public abstract void incrementStock(Integer idProdotto, int quantity);


	    public abstract Integer getStock(Integer idProdotto);


	    public abstract Integer getTotaleStock();


	    public abstract List<Product> findAll();

}
