package com.productcatalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productcatalog.model.Brand;

public interface IBrandRepository extends JpaRepository<Brand, Integer>{

}
