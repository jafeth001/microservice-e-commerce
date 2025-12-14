package com.ecommerce.product_service.service;

import com.ecommerce.product_service.dtos.APIResponse;
import com.ecommerce.product_service.dtos.ProductRequest;
import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {
    Mono<APIResponse> saveProduct(@Valid ProductRequest productRequest);

    Flux<APIResponse> getAllProducts();

    Mono<APIResponse> getProductBySkuCode(String skuCode);

    Mono<APIResponse> updateProduct(ProductRequest request, String id);

    Mono<APIResponse> deleteProduct(String id);
}
