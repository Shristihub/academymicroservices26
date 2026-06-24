package com.productview.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.productview.feign.ICatalogFeignClient;
import com.productview.model.Product;

import lombok.RequiredArgsConstructor;

//@Service
@RequiredArgsConstructor
public class CatalogViewFeignServiceImpl implements ICatalogViewService{
	
	private final ICatalogFeignClient feignClient;

	@Override
	public List<Product> getAllProducts() {
		return feignClient.getAllProducts();
	}

	@Override
	public List<Product> getByColor(String color) {
		return feignClient.getByColor(color);
	}

	@Override
	public List<Product> getByCategory(String category) {
		ResponseEntity<List<Product>> responseEntity =  feignClient.getByCategory(category);
		List<Product> products = responseEntity.getBody();
		return products;
	}

	@Override
	public Product getById(int productId) {
		ResponseEntity<Product> responseEntity = feignClient.getById(productId);
		Product product = responseEntity.getBody();
		return product;
	}
	
	

}
