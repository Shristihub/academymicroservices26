package com.productcatalog.service;

import java.util.List;

import com.productcatalog.exception.ProductNotFoundException;
import com.productcatalog.model.dtos.ProductDto;
import com.productcatalog.model.enums.OfferType;

public interface ICatalogService {
	
	  void addProduct(ProductDto productDto);
	  void updateProduct(ProductDto productDto);
	  void deleteProduct(int productId);
	  ProductDto getById(int productId) throws ProductNotFoundException;
	  	  
	  List<ProductDto> getAllProducts();
	  List<ProductDto> getByColor(String color)throws ProductNotFoundException;
	  
	  List<ProductDto> getByOffers(OfferType offerName)throws ProductNotFoundException;
	  
	  List<ProductDto> getByBrand(String brand)throws ProductNotFoundException;
	  List<ProductDto> getByCategory(String category)throws ProductNotFoundException;
	  
	  List<ProductDto> getByCategoryDelivery(String category, String deliveryType)throws ProductNotFoundException;
	  
	  List<ProductDto> getByNameContainsPayment(String choice, String payment)throws ProductNotFoundException;
	  
	  

}




