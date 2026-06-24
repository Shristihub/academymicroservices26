package com.productcart.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class CartItem {
	@Id
	@GeneratedValue (generator = "cartItem_gen",strategy = GenerationType.AUTO)
	@SequenceGenerator(name = "cartItem_gen",sequenceName = "cartItem_seq",initialValue = 51, allocationSize = 1)
	private Integer cartItemId;
	private String productName;
	private int productId;
	private double price;
	private int quantity;
	
	
	
	
	
	
	

}
