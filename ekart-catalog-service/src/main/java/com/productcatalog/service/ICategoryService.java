package com.productcatalog.service;

import com.productcatalog.exception.CategoryNotFoundException;
import com.productcatalog.model.dtos.CategoryDto;

public interface ICategoryService {
	  void addCategory(CategoryDto categoryDto);
	  void updateCategory(CategoryDto categoryDto);
	  void deleteCategory(int categoryId);
	  CategoryDto getById(int categoryId) throws CategoryNotFoundException;
	  	  
	

}
