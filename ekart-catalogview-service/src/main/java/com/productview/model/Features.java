package com.productview.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class Features {
	
	private Integer featuresId;
	private String material;
	private String color;
	private String description;

}