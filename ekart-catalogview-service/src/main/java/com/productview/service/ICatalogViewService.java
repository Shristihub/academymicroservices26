package com.productview.service;

import java.util.List;

import com.productview.model.Product;

public interface ICatalogViewService {
	List<Product> getAllProducts();
	List<Product> getByColor(String color);
	List<Product> getByCategory(String category);
	Product getById(int productId);

}
