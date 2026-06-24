package com.productview.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.productview.model.Product;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@Service
public class CatalogViewResilienceServiceImpl implements ICatalogViewService{

	// call the restend points of catalog-service
	// give the application anme of the other microservice
	private final String BASEURL = "http://product-catalog/catalog-service/v1/products";
	
	private RestClient restClient;
	public CatalogViewResilienceServiceImpl(@Qualifier("loadBalancedBuilder") RestClient.Builder restClientBuilder) {
		super();
		this.restClient = restClientBuilder.build();
	}

	@Override
	@RateLimiter(name="catalog-service",fallbackMethod = "fallbackGetAllRate")
	@CircuitBreaker(name="catalog-service",fallbackMethod = "fallbackGetAll")
	@Retry(name="catalog-service")
	public List<Product> getAllProducts() {
//		http://localhost:8081/catalog-service/v1/products
		return restClient.get()
		          .uri(BASEURL)
		          .retrieve()
		          .body(new ParameterizedTypeReference<>() {});
	}
	public List<Product> fallbackGetAll(Throwable e){
		System.out.println("Exception....."+e);
		return Collections.emptyList();
	}
	public List<Product> fallbackGetAllRate(RequestNotPermitted e){
		System.out.println("Request Not Permitted Exception....."+e);
		return Collections.emptyList();
	}
	
	@CircuitBreaker(name="catalog-service",fallbackMethod = "fallbackGetByColor")
	@Retry(name="catalog-service")
	@Override
	public List<Product> getByColor(String color) {
//		http://localhost:8081/catalog-service/v1/products/color?color=black
		return restClient.get()
		          .uri(BASEURL.concat("/color?color={color}"),color) // requestparam
		          .retrieve()
		          .body(new ParameterizedTypeReference<>() {});
	}
	public List<Product> fallbackGetByColor(String color,Throwable e){
		System.out.println("Exception....."+e);
		return Collections.emptyList();
	}
	

	@CircuitBreaker(name="catalog-service",fallbackMethod = "fallbackGetByCategory")
	@Retry(name="catalog-service")
	@Override
	public List<Product> getByCategory(String category) {
//		http://localhost:8081/catalog-service/v1/products/category/Electronics
		return restClient.get()
		          .uri(BASEURL.concat("/category/{category}"),category) // pathvariable
		          .retrieve()
		          .body(new ParameterizedTypeReference<>() {});
	}
	public List<Product> fallbackGetByCategory(String category,Throwable e){
		System.out.println("Exception....."+e);
		return Collections.emptyList();
	}

	@CircuitBreaker(name="catalog-service",fallbackMethod = "fallbackGetById")
	@Retry(name="catalog-service")
	@Override
	public Product getById(int productId) {
//		http://localhost:8081/catalog-service/v1/products/productId/1
		return restClient.get()
		          .uri(BASEURL.concat("/productId/{productId}"),productId) // pathvariable
		          .retrieve()
		          .body(Product.class);
	}

	public Product fallbackGetById(int productId,Throwable e) {
		System.out.println("Exception....."+e);
		return new Product();
	}
}
