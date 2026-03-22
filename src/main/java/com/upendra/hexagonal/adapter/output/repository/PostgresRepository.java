package com.upendra.hexagonal.adapter.output.repository;

import java.util.List;

import com.upendra.hexagonal.adapter.output.entity.Product;
import com.upendra.hexagonal.domain.port.output.ProductRepositoryPort;

public class PostgresRepository implements ProductRepositoryPort{

	@Override
	public void saveProduct(Product product) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Product findByProductCode(String productCode) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Product> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteProduct(Product product) {
		// TODO Auto-generated method stub
		
	}

}
