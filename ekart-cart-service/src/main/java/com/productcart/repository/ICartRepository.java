package com.productcart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productcart.model.Cart;

public interface ICartRepository extends JpaRepository<Cart, Integer> {

	//get the cart object by user id - returns one record
	Optional<Cart> findByUserId(int userId);

}
