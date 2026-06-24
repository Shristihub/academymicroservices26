package com.productcatalog.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productcatalog.model.dtos.CategoryDto;
import com.productcatalog.service.ICategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/catalog-service/v1")
@RequiredArgsConstructor
public class CategoryController {

	private final ICategoryService categoryService;
	
//	http://localhost:8081/catalog-service/v1/categories
	  @PostMapping("/categories")
	  ResponseEntity<Void> addCategory(@RequestBody @Valid CategoryDto categoryDto){
		 categoryService.addCategory(categoryDto);
		  return ResponseEntity.status(HttpStatus.CREATED).build();
	  }
	  
//	  http://localhost:8081/catalog-service/v1/categories
	  @PutMapping("/categories")
	  ResponseEntity<Void> updateCategory(@RequestBody CategoryDto categoryDto){
		 categoryService.updateCategory(categoryDto);
		  return ResponseEntity.status(HttpStatus.ACCEPTED).build();
	  }
	  
//	  http://localhost:8081/catalog-service/v1/categories/categoryId/1
	  @DeleteMapping("/categories/categoryId/{categoryId}")
	  ResponseEntity<Void> deleteCategory(@PathVariable int categoryId){
		 categoryService.deleteCategory(categoryId);
		  return ResponseEntity.status(HttpStatus.OK).build();
	  }
	  
//	  http://localhost:8081/catalog-service/v1/categories/categoryId/1
	  @GetMapping("/categories/categoryId/{categoryId}")
	  ResponseEntity<CategoryDto> getById(@PathVariable int categoryId) {
		  CategoryDto categoryDto =categoryService.getById(categoryId);
		  return ResponseEntity.ok(categoryDto);
	  }

	
}







