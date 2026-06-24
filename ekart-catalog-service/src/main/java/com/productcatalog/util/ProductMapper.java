package com.productcatalog.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.productcatalog.model.Brand;
import com.productcatalog.model.Category;
import com.productcatalog.model.Product;
import com.productcatalog.model.dtos.BrandDto;
import com.productcatalog.model.dtos.CategoryDto;
import com.productcatalog.model.dtos.ProductDto;

// doing conversion between dto and entity
@Component
public class ProductMapper {

	@Autowired
	private ModelMapper mapper;

	// convert product dto to product entity
	public Product convertToProductEntity(ProductDto productDto) {
		return mapper.map(productDto, Product.class);
	}

	// convert product entity to product dto
	public ProductDto convertToProductDto(Product product) {
		return mapper.map(product, ProductDto.class);
	}

	// convert brand dto to brand entity
	public Brand convertToBrandEntity(BrandDto brandDto) {
		return mapper.map(brandDto, Brand.class);
	}

	// convert brand entity to brand dto
	public BrandDto convertToBrandDto(Brand brand) {
		return mapper.map(brand, BrandDto.class);
	}

	// convert category dto to category entity
	public Category convertToCategoryEntity(CategoryDto categoryDto) {
		return mapper.map(categoryDto, Category.class);
	}

	// convert category entity to category dto
	public CategoryDto convertToCategoryDto(Category category) {
		return mapper.map(category, CategoryDto.class);
	}

}
