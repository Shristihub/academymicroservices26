package com.productcatalog.controllers;

import java.util.List;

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

import com.productcatalog.model.dtos.BrandDto;
import com.productcatalog.service.IBrandService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/catalog-service/v1")
@RequiredArgsConstructor
public class BrandController {

	private final IBrandService brandService;
	
//	http://localhost:8081/catalog-service/v1/brands
	  @PostMapping("/brands")
	  ResponseEntity<Void> addBrand(@RequestBody @Valid BrandDto brandDto){
		  brandService.addBrand(brandDto);
		  return ResponseEntity.status(HttpStatus.CREATED).build();
	  }
	  
//	  http://localhost:8081/catalog-service/v1/brands
	  @PutMapping("/brands")
	  ResponseEntity<Void> updateBrand(@RequestBody BrandDto brandDto){
		  brandService.updateBrand(brandDto);
		  return ResponseEntity.status(HttpStatus.ACCEPTED).build();
	  }
	  
//	  http://localhost:8081/catalog-service/v1/brands/brandId/1
	  @DeleteMapping("/brands/brandId/{brandId}")
	  ResponseEntity<Void> deleteBrand(@PathVariable int brandId){
		  brandService.deleteBrand(brandId);
		  return ResponseEntity.status(HttpStatus.OK).build();
	  }
	  
//	  http://localhost:8081/catalog-service/v1/brands/brandId/1
	  @GetMapping("/brands/brandId/{brandId}")
	  ResponseEntity<BrandDto> getById(@PathVariable int brandId) {
		  BrandDto brandDto = brandService.getById(brandId);
		  return ResponseEntity.ok(brandDto);
	  }
//	  http://localhost:8081/catalog-service/v1/brands
	  @GetMapping("/brands")	  
	  ResponseEntity<List<BrandDto>> getAllBrands(){
		  List<BrandDto> brands = brandService.getAllBrands();
		  return ResponseEntity.ok(brands);
	  }
	
}







