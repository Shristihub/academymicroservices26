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
public class CategoryDto {
	@NotBlank(message = "Category Name should not blank")
	private String categoryName;
	private Integer categoryId;

	
}
