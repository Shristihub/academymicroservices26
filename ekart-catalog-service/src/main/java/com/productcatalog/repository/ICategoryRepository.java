package com.productcatalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productcatalog.model.Category;

public interface ICategoryRepository extends JpaRepository<Category, Integer>{

}
