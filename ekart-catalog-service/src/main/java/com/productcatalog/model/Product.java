package com.productcatalog.model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Entity
public class Product {
	@Column(length = 30)
	private String productName;
	@Id
	@GeneratedValue  //to auto generate the id
	private Integer productId;
	private double price;
	private double ratings;
	
	@OneToOne(cascade = CascadeType.ALL) //save the dependent entities first
	@JoinColumn(name="features_id") // to give a different foreign key column name
	private Features features;
	
	@OneToMany(cascade = CascadeType.ALL) //,fetch = FetchType.EAGER) or use @Transactional
	// to avoid junction table.
	// foreign key to be saved to many side
	@JoinColumn(name="product_id")  // to avoid junction table.
	private Set<Offers> offersList;
	
	@ManyToOne //(cascade = CascadeType.MERGE)  or use @Transactional
	@JoinColumn(name="brand_id") // to give a proper foreign key column name
	private Brand brand;
	
	@ManyToMany//(fetch = FetchType.EAGER)  or use @Transactional
	@JoinTable(
			name="product_category",
			joinColumns = @JoinColumn(name="product_id"),
			inverseJoinColumns = @JoinColumn(name="category_id")
			)
	private Set<Category> categories;
	
	@ElementCollection
	@CollectionTable(name ="product_delivery", 
	                joinColumns = @JoinColumn(name="product_id"))
	@Column(name="deliver_type")
	private Set<String> deliveryTypes;
	@ElementCollection
	@CollectionTable(name ="product_payment", 
    joinColumns = @JoinColumn(name="product_id"))
	@Column(name="payment_mode")
	private Set<String> paymentModes;
	
	
	
}























