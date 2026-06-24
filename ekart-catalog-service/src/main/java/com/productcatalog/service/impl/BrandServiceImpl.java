package com.productcatalog.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.productcatalog.exception.BrandNotFoundException;
import com.productcatalog.model.Brand;
import com.productcatalog.model.dtos.BrandDto;
import com.productcatalog.repository.IBrandRepository;
import com.productcatalog.service.IBrandService;
import com.productcatalog.util.ProductMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements IBrandService {

	private final ProductMapper mapper;
	private final IBrandRepository brandRepository;

	@Override
	public void addBrand(BrandDto brandDto) {
		// conversion
		Brand brand = mapper.convertToBrandEntity(brandDto);
		// save to db
		brandRepository.save(brand);
	}

	@Override
	public void updateBrand(BrandDto brandDto) {
		// conversion
		Brand brand = mapper.convertToBrandEntity(brandDto);
		// save to db
		brandRepository.save(brand);
	}

	@Override
	public void deleteBrand(int brandId) {
		brandRepository.deleteById(brandId);
	}

	@Override
	public BrandDto getById(int brandId) throws BrandNotFoundException {
		Optional<Brand> brandopt = brandRepository.findById(brandId); 
		if(brandopt.isPresent()) {
			// get the brand
			Brand brand = brandopt.get();
			return mapper.convertToBrandDto(brand);
		}else
			throw new BrandNotFoundException("brand not available");
	}

	@Override
	public List<BrandDto> getAllBrands() {
		List<Brand> brands = brandRepository.findAll();
		return brands.stream()
				.map(brand->mapper.convertToBrandDto(brand))
				.toList();
	}

}














