package com.productcatalog.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.productcatalog.model.Product;
import com.productcatalog.model.enums.OfferType;

public interface ICatalogRepository extends JpaRepository<Product, Integer>{
	
//	List<Product> findByFeaturesColor(String color); //derived

//	custom query
	@Query("select p from Product p join p.features f where f.color=?1")
	List<Product> findByColor(String color); 
	
	@Query("select p from Product p join p.offersList o where o.offerName=?1")
	List<Product> findByOfferName(OfferType offerName); 
	
	@Query("select p from Product p join p.categories c where c.categoryName=?1")
	List<Product> findByCategory(String categoryName);
	
	@Query("select p from Product p join p.brand b where b.brandName=?1")
	List<Product> findByBrand(String brandName);
	
	@Query(
			"""
			select p from Product p 
			join p.categories c
			join p.deliveryTypes dt 
			where c.categoryName=?1
			and dt=?2
			
			""")
	List<Product> findByCategoryDelivery(String category, String deliveryType);
	
	@Query(
			"""
			select p from Product p 
			join p.paymentModes pm
			where p.productName like ?1
			and pm=?2
			
			""")
	List<Product> findByNameContainsPayment(String choice, String payment);
}












