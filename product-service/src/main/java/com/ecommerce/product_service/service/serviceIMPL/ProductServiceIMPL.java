package com.ecommerce.product_service.service.serviceIMPL;

import com.ecommerce.product_service.dtos.APIResponse;
import com.ecommerce.product_service.dtos.ProductRequest;
import com.ecommerce.product_service.dtos.ProductResponse;
import com.ecommerce.product_service.enums.StockStatus;
import com.ecommerce.product_service.exception.ProductAlreadyExistsException;
import com.ecommerce.product_service.exception.ProductNotFoundException;
import com.ecommerce.product_service.models.Product;
import com.ecommerce.product_service.repository.ProductRepository;
import com.ecommerce.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class ProductServiceIMPL implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Mono<APIResponse> saveProduct(ProductRequest productRequest) {

        return productRepository.findBySkuCode(productRequest.getSkuCode())
                .flatMap(existingProduct ->
                        Mono.error(new ProductAlreadyExistsException(
                                existingProduct.getName() + " already exists"
                        ))
                )
                .switchIfEmpty(
                        productRepository.save(
                                Product.builder()
                                        .skuCode(productRequest.getSkuCode())
                                        .amount(productRequest.getAmount())
                                        .name(productRequest.getName())
                                        .description(productRequest.getDescription())
                                        .build()
                        )
                )
                .map(savedProduct ->
                        APIResponse.builder()
                                .valid(true)
                                .object(savedProduct)
                                .error(null)
                                .build()
                );

    }

    @Override
    public Flux<APIResponse> getAllProducts() {
        return productRepository.findAll()
                .switchIfEmpty(
                        Flux.error(new ProductNotFoundException("No products available at the moment"))
                )
                .map(productResponse())

                .map(getApiResponseFunction());
    }

    @Override
    public Mono<APIResponse> getProductBySkuCode(String skuCode) {
        return productRepository.findBySkuCode(skuCode)
                .switchIfEmpty(Mono.error(new ProductNotFoundException("product not found with skuCode " + skuCode)))
                .map(productResponse())
                .map(getApiResponseFunction());
    }

    @Override
    public Mono<APIResponse> updateProduct(ProductRequest request, String id) {

        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ProductNotFoundException("Product not found with id " + id)))
                .flatMap(existingProduct -> {

                    if (request.getName() != null && !request.getName().isEmpty())
                        existingProduct.setName(request.getName());

                    if (request.getDescription() != null && !request.getDescription().isEmpty())
                        existingProduct.setDescription(request.getDescription());

                    if (request.getSkuCode() != null && !request.getSkuCode().isEmpty())
                        existingProduct.setSkuCode(request.getSkuCode());

                    if (request.getAmount() != null)
                        existingProduct.setAmount(request.getAmount());

                    return productRepository.save(existingProduct);
                })
                .map(productResponse())
                .map(updatedProduct -> APIResponse.builder()
                        .valid(true)
                        .object(updatedProduct)
                        .error(null)
                        .build());
    }


    @Override
    public Mono<APIResponse> deleteProduct(String id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ProductNotFoundException("Product not found with id " + id)))
                .flatMap(existingProduct ->
                        productRepository.delete(existingProduct)
                                .then(Mono.just((
                                        APIResponse.builder()
                                                .valid(true)
                                                .object(null)
                                                .error(null)
                                                .build()
                                )))
                );
    }

    private static Function<Product, ProductResponse> productResponse() {
        return existingProduct -> ProductResponse.builder()
                .id(existingProduct.getId())
                .skuCode(existingProduct.getSkuCode())
                .amount(existingProduct.getAmount())
                .description(existingProduct.getDescription())
                .name(existingProduct.getName())
                .stockStatus(existingProduct.getStock_status())
                .isAvailable(existingProduct.getStock_status() != null &&
                        existingProduct.getStock_status().equals(StockStatus.IN_STOCK))
                .build();
    }

    private static Function<ProductResponse, APIResponse> getApiResponseFunction() {
        return products -> APIResponse.builder()
                .valid(true)
                .object(products)
                .error(null)
                .build();
    }
}
