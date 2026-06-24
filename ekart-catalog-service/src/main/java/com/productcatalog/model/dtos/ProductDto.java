package com.productcatalog.model.dtos;

import java.util.Set;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString(exclude = "stock")
public class ProductDto {
	
	private Integer productId;
	@NotBlank(message = "Product Name should not be blank")
	@Size(min = 5,max = 50,message="Product Name should range between  5 and  50 chars")
	private String productName;
	@DecimalMin(inclusive = true,value = "1.0", message = "ratings cannot be below 1")
	@DecimalMax(inclusive = true,value="5.0",message = "ratings cannot be above 5")
	private double ratings;
	@Positive(message = "value should be greater than zero")
	private double price;
	@NotNull(message = "features should be added")
	private FeaturesDto features;
	@NotEmpty(message = "offes should not be empty")
	private Set<OffersDto> offersList;
	@NotNull(message = "brand should be added")
	private BrandDto brand;
	@NotEmpty(message = "categories should not be empty")
	private Set<CategoryDto> categories;
	@NotEmpty(message = "deliveryTypes can not be empty")
	private Set<@NotBlank String> deliveryTypes;
	@NotEmpty(message = "paymentModes should not be empty")
	private Set<@NotBlank String> paymentModes;

	private int stock;

}







