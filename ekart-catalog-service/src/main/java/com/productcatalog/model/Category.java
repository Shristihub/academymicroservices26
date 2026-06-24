package com.productcatalog.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(exclude = "products")
@ToString(exclude = "products")
@Entity
public class Category {
	@Id
	@GeneratedValue (generator = "category_gen",strategy = GenerationType.AUTO)
	@SequenceGenerator(name = "category_gen",sequenceName = "category_seq",initialValue = 100, allocationSize = 1)
	private Integer categoryId;
	@Column(length = 20)
	private String categoryName;
	@ManyToMany(mappedBy = "categories")
	private Set<Product> products;
	
	

}
