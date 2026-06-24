package com.productcart.service;

import com.productcart.model.dtos.CartDto;

public interface ICartService {
	String addToCart(int userId, int productId,  int quantity);
	String updateCart(int userId, int productId,  int quantity);
	CartDto removeFromCart(int userId, int productId);
	String clearCart(int userId);
	CartDto viewCart(int userId);
}
