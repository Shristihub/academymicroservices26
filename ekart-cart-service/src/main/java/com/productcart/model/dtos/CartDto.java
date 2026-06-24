package com.productcart.model.dtos;

import java.util.List;

import com.productcart.model.CartItem;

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
public class CartDto {
	private Integer cartId;
	private int userId; // cart specific to an user
	private List<CartItem> cartItems;
	private double totalPrice;

}








