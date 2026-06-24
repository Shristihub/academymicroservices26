package com.productcart.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.productcart.model.dtos.Product;

@FeignClient(name = "product-catalog")
public interface ICatalogFeignClient {
	
	// http://product-catalog/catalog-service/v1/products/productId/1
	@GetMapping("/catalog-service/v1/products/productId/{productId}")
	ResponseEntity<Product> getById(@PathVariable int productId);

}
