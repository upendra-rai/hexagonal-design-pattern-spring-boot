package com.upendra.hexagonal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.upendra.hexagonal.domain.port.output.ProductRepositoryPort;
import com.upendra.hexagonal.domain.service.ProductService;

@Configuration
public class ProductConfig {

	@Bean
	public ProductService productService(ProductRepositoryPort productRepositoryPort) {
		return new ProductService(productRepositoryPort);

	}

}
