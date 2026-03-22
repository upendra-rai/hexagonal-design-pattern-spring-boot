package com.upendra.hexagonal.adapter.input.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.upendra.hexagonal.adapter.output.entity.Product;
import com.upendra.hexagonal.domain.port.input.ProductUseCase;

@Component
public class ProductKafkaConsumer {

	@Autowired
	private ProductUseCase productUseCase;

	// @KafkaListener(topics = "product-create-topic", groupId = "product-group")
	public void consume(String message) throws JsonProcessingException {
		ObjectMapper mapper = new ObjectMapper();
		Product product = mapper.readValue(message, Product.class);
		productUseCase.createProduct(product);
		System.out.println("Order placed via Kafka");

	}

}
