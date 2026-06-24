package com.productview.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productview.model.Product;
import com.productview.service.ICatalogViewService;

@RestController
@RequestMapping("/catalogview-service/v1")
public class CatalogViewController {
	
	@Autowired
	private ICatalogViewService viewService;

	
//	http://localhost:8082/catalogview-service/v1/products
	@GetMapping("/products")
	ResponseEntity<List<Product>> viewProducts() {
		return ResponseEntity.ok(viewService.getAllProducts());
	}
//	http://localhost:8082/catalogview-service/v1/products/color/black
	@GetMapping("/products/color/{color}")
	ResponseEntity<List<Product>> viewProductsByColor(@PathVariable String color) {
		List<Product> products = viewService.getByColor(color);
		return ResponseEntity.ok(products);
	}
	
//	http://localhost:8082/catalogview-service/v1/products/category/Electronics
	@GetMapping("/products/category/{categoryName}")
	ResponseEntity<List<Product>> viewProductsByCategory(@PathVariable String categoryName) {
		List<Product> products = viewService.getByCategory(categoryName);
		return ResponseEntity.ok(products);
	}
	
//	http://localhost:8082/catalogview-service/v1/products/productId/1
	@GetMapping("/products/productId/{productId}")
	ResponseEntity<Product> viewById(@PathVariable int productId) {
		Product product = viewService.getById(productId);
		return ResponseEntity.ok(product);
	}
	
}
















