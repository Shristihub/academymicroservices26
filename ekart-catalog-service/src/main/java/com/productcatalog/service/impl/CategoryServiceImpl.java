package com.productcatalog.service.impl;

import org.springframework.stereotype.Service;

import com.productcatalog.exception.CategoryNotFoundException;
import com.productcatalog.model.Category;
import com.productcatalog.model.dtos.CategoryDto;
import com.productcatalog.repository.ICategoryRepository;
import com.productcatalog.service.ICategoryService;
import com.productcatalog.util.ProductMapper;

@Service
public class CategoryServiceImpl implements ICategoryService{
	
	private ICategoryRepository categoryRepository;
    private ProductMapper mapper;
    
	public CategoryServiceImpl(ICategoryRepository categoryRepository, ProductMapper mapper) {
		super();
		this.categoryRepository = categoryRepository;
		this.mapper = mapper;
	}

	@Override
	public void addCategory(CategoryDto categoryDto) {
		Category category =  mapper.convertToCategoryEntity(categoryDto);
		categoryRepository.save(category);
	}

	@Override
	public void updateCategory(CategoryDto categoryDto) {
		Category category =  mapper.convertToCategoryEntity(categoryDto);
		categoryRepository.save(category);		
	}

	@Override
	public void deleteCategory(int categoryId) {
		categoryRepository.deleteById(categoryId);
		
	}

	@Override
	public CategoryDto getById(int categoryId) throws CategoryNotFoundException {
		Category category = categoryRepository.findById(categoryId)
		           .orElseThrow(()-> new CategoryNotFoundException("invalid category"));
		return mapper.convertToCategoryDto(category);
		
	 
	}

	
	
}









