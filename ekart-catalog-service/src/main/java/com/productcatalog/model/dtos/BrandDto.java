package com.productcatalog.model.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class BrandDto {
	@NotBlank(message = "Brand Name should not blank")
	private String brandName;
	private Integer brandId;

	
}
