package com.upendra.hexagonal.adapter.output.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.upendra.hexagonal.adapter.output.entity.Product;
import com.upendra.hexagonal.domain.port.output.ProductRepositoryPort;

@Repository
public class JpaProductRepository implements ProductRepositoryPort {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public void saveProduct(Product product) {
		productRepository.save(product);
	}

	@Override
	public Product findByProductCode(String productCode) {
		return productRepository.findByProductCode(productCode);
	}

	@Override
	public List<Product> findAll() {
		return productRepository.findAll();
	}

	@Override
	public void deleteProduct(Product product) {
		productRepository.delete(product);

	}

}
