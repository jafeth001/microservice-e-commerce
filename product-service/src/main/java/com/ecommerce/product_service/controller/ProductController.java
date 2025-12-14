package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.dtos.APIResponse;
import com.ecommerce.product_service.dtos.ProductRequest;
import com.ecommerce.product_service.service.ProductService;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON, produces = MediaType.APPLICATION_JSON)
    public Mono<APIResponse> saveProduct(@RequestBody ProductRequest productRequest) {
        return productService.saveProduct(productRequest);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON)
    public Flux<APIResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping(value = "/{skuCode}", produces = MediaType.APPLICATION_JSON)
    public Mono<APIResponse> getProductBySkuCode(@PathVariable String skuCode) {
        return productService.getProductBySkuCode(skuCode);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON, produces = MediaType.APPLICATION_JSON)
    public Mono<APIResponse> updateProduct(@PathVariable String id, @RequestBody ProductRequest productRequest) {
        return productService.updateProduct(productRequest, id);

    }

    @DeleteMapping("/{id}")
    public Mono<APIResponse> deleteProduct(@PathVariable String id) {
        return productService.deleteProduct(id);
    }
}
