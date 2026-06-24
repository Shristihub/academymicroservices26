package com.productcatalog.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productcatalog.exception.ProductNotFoundException;
import com.productcatalog.feign.IInventoryFeignClient;
import com.productcatalog.model.Product;
import com.productcatalog.model.dtos.ProductDto;
import com.productcatalog.model.enums.OfferType;
import com.productcatalog.repository.ICatalogRepository;
import com.productcatalog.service.ICatalogService;
import com.productcatalog.util.ProductMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
@Transactional
public class CatalogServiceImpl implements ICatalogService {

  	private final ICatalogRepository catalogRepository;
  	private final ProductMapper mapper;
  	private final IInventoryFeignClient feignClient;

	@Override
	@Transactional
	public void addProduct(ProductDto productDto) {
		// convert dto object into entity
		Product product = mapper.convertToProductEntity(productDto);
		// save the entity in the db and this returns a saved product
		Product savedProduct = catalogRepository.save(product);
		//get the product Id from savedProduct object
		int productId = savedProduct.getProductId();
		//get the stock from ProductDto object
		int stock = productDto.getStock();
		//autowire the interface and call the method
		String result =  feignClient.addStock(productId, stock);
		System.out.println(result);
	}

	@Override
	public void deleteProduct(int productId) {
		catalogRepository.deleteById(productId);

	}

	@Override
	public void updateProduct(ProductDto productDto) {
		// convert dto object into entity
		Product product = mapper.convertToProductEntity(productDto);
		// save the entity in the db
		catalogRepository.save(product);

	}

	@Override
	public ProductDto getById(int productId) throws ProductNotFoundException {
		//call findById - returns Optional
		Optional<Product> productopt = catalogRepository.findById(productId);
		//check if optional has value
		if(productopt.isPresent()) {
			//get the product object
			Product product = productopt.get();
			//convert to dto and return
			return mapper.convertToProductDto(product);
			// to write in a single line
//			return mapper.convertToProductDto(productopt.get());
			//else throw exception
		}else 
			throw new ProductNotFoundException("invalid id");
		
	}

	@Override
	public List<ProductDto> getAllProducts() {
		List<Product> products =  catalogRepository.findAll();
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
		
	}

	@Override
	public List<ProductDto> getByColor(String color) throws ProductNotFoundException {
		List<Product> products =  catalogRepository.findByColor(color);
		if(products.isEmpty())
			throw new ProductNotFoundException("product with this color not available");
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
		
	}

	@Override
	public List<ProductDto> getByOffers(OfferType offerName) throws ProductNotFoundException {
		List<Product> products =  catalogRepository.findByOfferName(offerName);
		if(products.isEmpty())
			throw new ProductNotFoundException("product with this offer not available");
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
		
	}

	@Override
	public List<ProductDto> getByBrand(String brandName) throws ProductNotFoundException {
		List<Product> products =  catalogRepository.findByBrand(brandName);
		if(products.isEmpty())
			throw new ProductNotFoundException("product in this brand not available");
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
	}

	@Override
	public List<ProductDto> getByCategory(String categoryName) throws ProductNotFoundException {
		List<Product> products =  catalogRepository.findByCategory(categoryName);
		if(products.isEmpty())
			throw new ProductNotFoundException("product in this category not available");
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
	}

	@Override
	public List<ProductDto> getByCategoryDelivery(String category, String deliveryType)
			throws ProductNotFoundException {
		List<Product> products =  catalogRepository.findByCategoryDelivery(category, deliveryType);
		if(products.isEmpty())
			throw new ProductNotFoundException("product in this category not available");
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
	}

	@Override
	public List<ProductDto> getByNameContainsPayment(String choice, String payment) throws ProductNotFoundException {
		List<Product> products =  catalogRepository
				.findByNameContainsPayment("%"+choice+"%", payment);
		if(products.isEmpty())
			throw new ProductNotFoundException("product in this category not available");
		return products.stream()
		 // take one product entity object and convert to product dto 
			.map(product->mapper.convertToProductDto(product))
		 // returns a list of productDtos
			.toList();
	}

	

	

	

	

	

	



}










