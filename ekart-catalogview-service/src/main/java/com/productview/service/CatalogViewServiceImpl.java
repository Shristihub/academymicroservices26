package com.productview.service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.productview.model.Product;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

//@Service
public class CatalogViewServiceImpl implements ICatalogViewService{
	
	// call the restend points of catalog-service
	// give the application anme of the other microservice
	private final String BASEURL = "http://product-catalog/catalog-service/v1/products";
	
	private RestClient restClient;
	public CatalogViewServiceImpl(@Qualifier("loadBalancedBuilder") RestClient.Builder restClientBuilder) {
		super();
		this.restClient = restClientBuilder.build();
	}

	@Override
	public List<Product> getAllProducts() {
//		http://localhost:8081/catalog-service/v1/products
		return restClient.get()
		          .uri(BASEURL)
		          .retrieve()
		          .body(new ParameterizedTypeReference<>() {});
	}

	
	
	
	@Override
	public List<Product> getByColor(String color) {
//		http://localhost:8081/catalog-service/v1/products/color?color=black
		return restClient.get()
		          .uri(BASEURL.concat("/color?color={color}"),color) // requestparam
		          .retrieve()
		          .body(new ParameterizedTypeReference<>() {});
	}

	@Override
	public List<Product> getByCategory(String category) {
//		http://localhost:8081/catalog-service/v1/products/category/Electronics
		return restClient.get()
		          .uri(BASEURL.concat("/category/{category}"),category) // pathvariable
		          .retrieve()
		          .body(new ParameterizedTypeReference<>() {});
	}

	@Override
	public Product getById(int productId) {
//		http://localhost:8081/catalog-service/v1/products/productId/1
		return restClient.get()
		          .uri(BASEURL.concat("/productId/{productId}"),productId) // pathvariable
		          .retrieve()
		          .body(Product.class);
	}

}
