package com.productview.model;

import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class Product {
	
	private Integer productId;
	private String productName;
	private double ratings;
	private double price;
	private Features features;
	private Set<Offers> offersList;
	private Brand brand;
	private Set<Category> categories;
	private Set<String> deliveryTypes;
	private Set<String> paymentModes;


}

