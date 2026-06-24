package com.productcatalog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productcatalog.model.dtos.ProductDto;
import com.productcatalog.model.enums.OfferType;
import com.productcatalog.service.ICatalogService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/catalog-service/v1")
@RequiredArgsConstructor
@RefreshScope
public class CatalogController {
	@Autowired
	private final ICatalogService catalogService;
	@Value("${message}")
	private String message;
	
//	http://localhost:8081/catalog-service/v1/show
	@GetMapping("/show")
	String getMessage() {
		return message;
	}

//	http://localhost:8081/catalog-service/v1/products
	@PostMapping("/products")
	ResponseEntity<Void> addProduct(@RequestBody @Valid ProductDto productDto) {
		catalogService.addProduct(productDto);
		return ResponseEntity.status(HttpStatus.CREATED).build();

	}

	
//	http://localhost:8081/catalog-service/v1/products
	@PutMapping("/products")
	ResponseEntity<Void> updateProduct(@RequestBody ProductDto productDto) {
		catalogService.updateProduct(productDto);
		return ResponseEntity.status(HttpStatus.ACCEPTED).build();
	}
	
//	http://localhost:8081/catalog-service/v1/products/productId/1
	@DeleteMapping("/products/productId/{productId}")
	ResponseEntity<Void> deleteProduct(@PathVariable int productId) {
		catalogService.deleteProduct(productId);
		return ResponseEntity.status(HttpStatus.OK).build();
	}

//	http://localhost:8081/catalog-service/v1/products/productId/1
	@GetMapping("/products/productId/{productId}")
	ResponseEntity<ProductDto> getById(@PathVariable int productId) {
		ProductDto productDto = catalogService.getById(productId);
		return ResponseEntity.ok(productDto);
	}
//	http://localhost:8081/catalog-service/v1/products
	@GetMapping("/products")
	ResponseEntity<List<ProductDto>> getAllProducts() {
		List<ProductDto> productDtos = catalogService.getAllProducts();
		return ResponseEntity.ok(productDtos);
	}

//	http://localhost:8081/catalog-service/v1/products/color?color=black
	@GetMapping("/products/color")
	ResponseEntity<List<ProductDto>> getByColor(@RequestParam String color) {
		List<ProductDto> productDtos = catalogService.getByColor(color);
		return ResponseEntity.ok(productDtos);
	}

//	http://localhost:8081/catalog-service/v1/products/offers/CASHBACK
	@GetMapping("/products/offers/{offerName}")
	ResponseEntity<List<ProductDto>> getByOfferName(@PathVariable String offerName) {
		List<ProductDto> productDtos = catalogService.getByOffers(OfferType.valueOf(offerName.toUpperCase()));
		return ResponseEntity.ok(productDtos);
	}
	
//	http://localhost:8081/catalog-service/v1/products/brand/Samsung
	@GetMapping("/products/brand/{brand}")
	ResponseEntity<List<ProductDto>> getByBrandName(@PathVariable("brand") String brandName) {
		List<ProductDto> productDtos = catalogService.getByBrand(brandName);
		return ResponseEntity.ok(productDtos);
	}
	
//	http://localhost:8081/catalog-service/v1/products/category/Electronics
	@GetMapping("/products/category/{categoryName}")
	ResponseEntity<List<ProductDto>> getByCategory(@PathVariable String categoryName) {
		List<ProductDto> productDtos = catalogService.getByCategory(categoryName);
		return ResponseEntity.ok(productDtos);
	}
	

//	http://localhost:8081/catalog-service/v1/products/category/Electronics/delivery/PRIME
	@GetMapping("/products/category/{categoryName}/delivery/{deliveryType}")
	ResponseEntity<List<ProductDto>> getByCategoryDelivery(@PathVariable String categoryName,
			@PathVariable String deliveryType) {
		List<ProductDto> productDtos = catalogService.getByCategoryDelivery(categoryName, deliveryType);
		return ResponseEntity.ok(productDtos);
	}
	
//	http://localhost:8081/catalog-service/v1/products/productName/Bottle/payment/cod
	@GetMapping("/products/productName/{choice}/payment/{mode}")
	ResponseEntity<List<ProductDto>> getByNameContainsPayment(@PathVariable String choice,
			@PathVariable("mode") String paymentMode) {
		List<ProductDto> productDtos = catalogService.getByNameContainsPayment(choice, paymentMode);
		return ResponseEntity.ok(productDtos);
	}
}
















