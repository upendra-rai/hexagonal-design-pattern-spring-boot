package com.upendra.hexagonal.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.upendra.hexagonal.adapter.output.entity.Product;
import com.upendra.hexagonal.domain.port.input.ProductUseCase;
import com.upendra.hexagonal.domain.port.output.ProductRepositoryPort;

public class ProductService implements ProductUseCase {

	private final ProductRepositoryPort productRepositoryPort;

	public ProductService(ProductRepositoryPort productRepositoryPort) {
		this.productRepositoryPort = productRepositoryPort;
	}

	@Override
	public void createProduct(Product request) {
		productRepositoryPort.saveProduct(request);
	}

	@Override
	public Product getProduct(String productCode) {
		return productRepositoryPort.findByProductCode(productCode);
	}

	@Override
	public List<Product> getAllProducts() {
		return productRepositoryPort.findAll();
	}

	@Override
	public void deleteProduct(String productCode) {
		Product product = productRepositoryPort.findByProductCode(productCode);
		productRepositoryPort.deleteProduct(product);

	}

}
