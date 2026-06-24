package com.productcart.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.productcart.config.AppConfig;
import com.productcart.feign.ICatalogFeignClient;
import com.productcart.model.Cart;
import com.productcart.model.CartItem;
import com.productcart.model.dtos.CartDto;
import com.productcart.model.dtos.Product;
import com.productcart.repository.ICartRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements ICartService {

	private final ICartRepository cartRepository;
	private final ICatalogFeignClient feignClient;
	private final ModelMapper mapper;
    

	@Override
	@CircuitBreaker(name="catalog-service",fallbackMethod = "fallbackAddToCart")
	public String addToCart(int userId, int productId, int quantity) {
		// check if the cart table has this userId
		// if yes return the existing cart
		Cart cart = cartRepository.findByUserId(userId)
				// or else create a new cart
				.orElseGet(() -> {
					Cart newcart = new Cart();
					newcart.setCartItems(new ArrayList<>());
					return newcart;
				});
		
		// check if product is available - make api call using feign
		ResponseEntity<Product> productResponse = feignClient.getById(productId);
		// get the product fromthe body
		Product product = productResponse.getBody();
		// if cartItems in the cart is empty
		if (cart.getCartItems().isEmpty()) {
			// create a cartItem
			CartItem cartItem = new CartItem();
			cartItem.setProductId(productId);
			cartItem.setProductName(product.getProductName());
			cartItem.setPrice(product.getPrice());
			cartItem.setQuantity(quantity);
			// add the cartItem to the list in the cart
			cart.getCartItems().add(cartItem);
		} else {
			// if cart is not empty get the existingCart Items
			List<CartItem> existingCartItems = cart.getCartItems();
			// check if the product with this productId is in the cart
			Optional<CartItem> existingItemOpt = existingCartItems.stream()
					.filter(item -> item.getProductId() == productId).findFirst();
			// check if optional has value
			if (existingItemOpt.isPresent()) {
				// get the existing product
				CartItem existingCartItem = existingItemOpt.get();
				// get the existing quantity and add to the one coming in
				int existingQuant = existingCartItem.getQuantity();
				// add the quantity from parameter
				existingCartItem.setQuantity(quantity + existingQuant);
				// set the list of cartItems to Cart
				cart.setCartItems(existingCartItems);
			} else {
				// create a cartItem
				CartItem cartItem = new CartItem();
				cartItem.setProductId(productId);
				cartItem.setProductName(product.getProductName());
				cartItem.setPrice(product.getPrice());
				cartItem.setQuantity(quantity);
				// add the cartItem to the list in the cart
				System.out.println(cart);
				cart.getCartItems().add(cartItem);
			}
		}
		// set the userId;
		cart.setUserId(userId);
		// get the acrtItems- stream and calculate totalprice
		double totalPrice = cart.getCartItems().stream()
				.mapToDouble(cartItem -> cartItem.getPrice() * cartItem.getQuantity()).sum();
		cart.setTotalPrice(totalPrice);
		cartRepository.save(cart);
		System.out.println(cart);
		return "added to cart";
	}
	
	public String fallbackAddToCart(int userId, int productId, int quantity,Throwable e) {
		System.out.println(e.getMessage());
		System.out.println("Exception "+e);
		return "Service unavailble";
		
	}
	

	@Override
	public String updateCart(int userId, int productId, int quantity) {
		// check if the cart table has this userId
		// if yes return the existing cart
		Cart cart = cartRepository.findByUserId(userId)
				// or else create a new cart
				.orElseGet(() -> {
					Cart newcart = new Cart();
					newcart.setCartItems(new ArrayList<>());
					return newcart;
				});
		System.out.println(cart);
		// check if product is available - make api call using feign
		ResponseEntity<Product> productResponse = feignClient.getById(productId);
		// get the product fromthe body
		Product product = productResponse.getBody();
		// if cartItems in the cart is empty
		if (cart.getCartItems().isEmpty()) {
			// create a cartItem
			CartItem cartItem = new CartItem();
			cartItem.setProductId(productId);
			cartItem.setProductName(product.getProductName());
			cartItem.setPrice(product.getPrice());
			cartItem.setQuantity(quantity);
			// add the cartItem to the list in the cart
			cart.getCartItems().add(cartItem);
		} else {
			// if cart is not empty get the existingCart Items
			List<CartItem> existingCartItems = cart.getCartItems();
			// check if the product with this productId is in the cart
			Optional<CartItem> existingItemOpt = existingCartItems.stream()
					.filter(item -> item.getProductId() == productId).findFirst();
			// check if optional has value
			if (existingItemOpt.isPresent()) {
				// get the existing product
				CartItem existingCartItem = existingItemOpt.get();
				// get the existing quantity and add to the one coming in
				int existingQuant = existingCartItem.getQuantity();
				// add the quantity from parameter
				existingCartItem.setQuantity(quantity + existingQuant);
				// set the list of cartItems to Cart
				cart.setCartItems(existingCartItems);
			} else {
				// create a cartItem
				CartItem cartItem = new CartItem();
				cartItem.setProductId(productId);
				cartItem.setProductName(product.getProductName());
				cartItem.setPrice(product.getPrice());
				cartItem.setQuantity(quantity);
				// add the cartItem to the list in the cart
				cart.getCartItems().add(cartItem);
			}
		}
		// set the userId;
		cart.setUserId(userId);
		// get the acrtItems- stream and calculate totalprice
		double totalPrice = cart.getCartItems().stream()
				.mapToDouble(cartItem -> cartItem.getPrice() * cartItem.getQuantity()).sum();
		cart.setTotalPrice(totalPrice);
		cartRepository.save(cart);
		return "cart updated";
	}

	@Override
	public CartDto removeFromCart(int userId, int productId) {
		// check if the cart table has this userId
		// if yes return the existing cart
		Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("cart not available"));
		// get the cartItems
		List<CartItem> cartItems = cart.getCartItems();
		// get the item with this productId
		Optional<CartItem> cartItemOpt = 
				cartItems.stream()
				.filter(item -> item.getProductId() == productId)
				.findFirst();
		// check if optional has value
		if (cartItemOpt.isPresent()) {
			// get the cartItem
			CartItem itemTobeRemoved = cartItemOpt.get();
			System.out.println(itemTobeRemoved);
			// then remove from the existing list
			cartItems.remove(itemTobeRemoved);
		}
		// set the cartItems to the cart
		cart.setCartItems(cartItems);
		// get the acrtItems- stream and calculate totalprice
		double totalPrice = cart.getCartItems().stream()
		.mapToDouble(cartItem -> cartItem.getPrice() * cartItem.getQuantity()).sum();
		cart.setTotalPrice(totalPrice);
		// save the cart
		Cart savedCart = cartRepository.save(cart);
		// use the ModelMapper to do the conversion
		return mapper.map(savedCart, CartDto.class);
	}

	@Override
	public String clearCart(int userId) {
		// check if the cart table has this userId
		// if yes return the existing cart
		Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("cart not available"));
		cartRepository.delete(cart);
		return "Cart deleted";
	}

	@Override
	public CartDto viewCart(int userId) {
		Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("cart not available"));
		// use the ModelMapper to do the conversion
		return mapper.map(cart, CartDto.class);
	}

}
