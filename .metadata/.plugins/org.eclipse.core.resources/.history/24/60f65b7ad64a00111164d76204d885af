package com.productview.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.productview.model.Product;

//@Service
public class CatalogViewLoadServiceImpl implements ICatalogViewService{
	
	// call the restend points of catalog-service
	// give the application anme of the other microservice
	private final String BASEURL = "http://product-catalog/catalog-service/v1/products";
	
	@Autowired
	private LoadBalancerClient loadBalancerClient;
	@Autowired
	private DiscoveryClient discoveryClient;
	
	private RestClient restClient;
	public CatalogViewLoadServiceImpl(@Qualifier("loadBalancedBuilder") RestClient.Builder restClientBuilder) {
		super();
		this.restClient = restClientBuilder.build();
	}

	@Override
	public List<Product> getAllProducts() {
		ServiceInstance instance = loadBalancerClient.choose("product-catalog");
		System.out.println("...............");
		System.out.println("Host "+instance.getHost());
		System.out.println("instanceId "+instance.getInstanceId());
		System.out.println("Port "+instance.getPort());
		System.out.println("Scheme "+instance.getScheme());
		System.out.println("ServiceId "+instance.getServiceId());
		System.out.println("...............");
		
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
		List<ServiceInstance> instances = discoveryClient.getInstances("product-catalog");
		instances.forEach(instance->{
			System.out.println("...............");
			System.out.println("Host "+instance.getHost());
			System.out.println("instanceId "+instance.getInstanceId());
			System.out.println("Port "+instance.getPort());
			System.out.println("Scheme "+instance.getScheme());
			System.out.println("ServiceId "+instance.getServiceId());
			System.out.println("...............");
		});
		
//		http://localhost:8081/catalog-service/v1/products/productId/1
		return restClient.get()
		          .uri(BASEURL.concat("/productId/{productId}"),productId) // pathvariable
		          .retrieve()
		          .body(Product.class);
	}

}
