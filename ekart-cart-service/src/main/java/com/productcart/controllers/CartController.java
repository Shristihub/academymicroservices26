package com.productcart.controllers;

import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productcart.model.dtos.CartDto;
import com.productcart.service.ICartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cart-service/v1")
@RequiredArgsConstructor
@RefreshScope
public class CartController {

	private final ICartService cartService;
 
	//http://localhost:8086/cart-service/v1/cart/add?userId=1&productId=1&quantity=10
	@GetMapping("/cart/add")
	ResponseEntity<String> addToCart(@RequestParam int userId, @RequestParam int productId,
			@RequestParam int quantity) {
		String result = cartService.addToCart(userId, productId, quantity);
		return ResponseEntity.ok(result);

	}
	//http://localhost:8086/cart-service/v1/cart/view/userId/1
	@GetMapping("/cart/view/userId/{userId}")
	ResponseEntity<CartDto> viewCart(@PathVariable int userId) {
		CartDto cartDto = cartService.viewCart(userId);
		return ResponseEntity.ok(cartDto);
	}
	//http://localhost:8086/cart-service/v1/cart/update?userId=1&productId=1&quantity=10
	@GetMapping("/cart/update")
	ResponseEntity<String> updateCart(@RequestParam int userId, @RequestParam int productId,
			@RequestParam int quantity) {
		String result = cartService.updateCart(userId, productId, quantity);
		return ResponseEntity.ok(result);
	}
	//http://localhost:8086/cart-service/v1/cart/remove?userId=1&productId=1
	@GetMapping("/cart/remove")
	ResponseEntity<CartDto> removeFromCart(@RequestParam int userId, @RequestParam int productId) {
		CartDto cartDto = cartService.removeFromCart(userId, productId);
		return ResponseEntity.ok(cartDto);
	}
	
	//http://localhost:8086/cart-service/v1/cart/clear/userId/1
	@DeleteMapping("/cart/clear/userId/{userId}")
	ResponseEntity<String> clearCart(@PathVariable int userId) {
		String result = cartService.clearCart(userId);
		return ResponseEntity.ok(result);
	}

}
