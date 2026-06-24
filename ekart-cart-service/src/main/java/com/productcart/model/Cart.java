package com.productcart.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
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
public class Cart {
	@Id
	@GeneratedValue (generator = "cart_gen",strategy = GenerationType.AUTO)
	@SequenceGenerator(name = "cart_gen",sequenceName = "cart_seq",initialValue = 101, allocationSize = 1)
	private Integer cartId;
	private int userId; // cart specific to an user
	@OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
	@JoinColumn(name = "cart_id")
	private List<CartItem> cartItems;
	private double totalPrice;

}








