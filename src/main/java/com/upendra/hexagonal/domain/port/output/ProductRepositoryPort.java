package com.upendra.hexagonal.domain.port.output;

import java.util.List;

import com.upendra.hexagonal.adapter.output.entity.Product;

public interface ProductRepositoryPort {

	void saveProduct(Product product);

	Product findByProductCode(String productCode);

	List<Product> findAll();

	void deleteProduct(Product product);
	
	

}
