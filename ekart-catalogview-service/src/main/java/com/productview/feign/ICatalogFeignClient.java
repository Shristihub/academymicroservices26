package com.productview.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.productview.model.Product;

@FeignClient(name = "product-catalog") // application name
public interface ICatalogFeignClient {

	// http://product-catalog/catalog-service/v1/products/productId/1
	@GetMapping("/catalog-service/v1/products/productId/{productId}")
	ResponseEntity<Product> getById(@PathVariable int productId);

//	http://product-catalog/catalog-service/v1/products
	@GetMapping("/catalog-service/v1/products")
	List<Product> getAllProducts();

//	http://product-catalog/catalog-service/v1/products/category/Electronics
	@GetMapping("/catalog-service/v1/products/category/{categoryName}")
	ResponseEntity<List<Product>> getByCategory(@PathVariable String categoryName);

//	http://product-catalog/catalog-service/v1/products/color?color=black
	@GetMapping("/catalog-service/v1/products/color")
	List<Product> getByColor(@RequestParam String color);
}
