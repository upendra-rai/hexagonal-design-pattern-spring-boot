package com.upendra.hexagonal.domain.port.input;

import java.util.List;

import com.upendra.hexagonal.adapter.output.entity.Product;

public interface ProductUseCase {

	void createProduct(Product request);

	Product getProduct(String productCode);

	List<Product> getAllProducts();

	void deleteProduct(String productCode);

}
