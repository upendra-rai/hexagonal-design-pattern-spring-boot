package com.upendra.hexagonal.adapter.input.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upendra.hexagonal.adapter.output.entity.Product;
import com.upendra.hexagonal.domain.port.input.ProductUseCase;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/api/products")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Product API", description = "Operations related to products")
public class ProductController {

	private final ProductUseCase productUseCase;

	@Operation(summary = "Create Product", description = "Creates a new product in the system")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Product created successfully"),
			@ApiResponse(responseCode = "400", description = "Invalid request"),
			@ApiResponse(responseCode = "500", description = "Internal server error") })
	@PostMapping
	public ResponseEntity<Void> createProduct(@Valid @RequestBody Product request) {
		log.info("Create product request received for sku: {}", request.getSku());
		productUseCase.createProduct(request);
		log.info("Product created successfully for sku: {}", request.getSku());
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@Operation(summary = "Get Product", description = "Fetch product details using productCode")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product fetched successfully"),
			@ApiResponse(responseCode = "404", description = "Product not found"),
			@ApiResponse(responseCode = "500", description = "Internal server error") })
	@GetMapping("/{productCode}")
	public ResponseEntity<Product> getProduct(
			@Parameter(description = "Unique product code", example = "PROD-001") @PathVariable String productCode) {
		log.info("Fetching product with productCode: {}", productCode);
		Product product = productUseCase.getProduct(productCode);
		return ResponseEntity.ok(product);
	}
}