package com.upendra.hexagonal.adapter.output.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upendra.hexagonal.adapter.output.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	Product findByProductCode(String productCode);

}
