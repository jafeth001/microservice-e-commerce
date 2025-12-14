package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.dtos.ProductRequest;
import com.ecommerce.product_service.models.Product;
import com.ecommerce.product_service.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static reactor.core.publisher.Mono.when;

@SpringBootTest
class ProductControllerTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc mockMvc;

    @InjectMocks
    private ProductController productController;

    @MockBean
    private ProductService productService;

    private ProductRequest request;

    @BeforeEach
    void setUp() {


        request = ProductRequest.builder()
                .name("Samsung")
                .description("Samsung 14 Edge")
                .amount(BigDecimal.valueOf(12000.50))
                .skuCode("sku12345")
                .build();

    }

    @AfterEach
    void tearDown() {
        Mockito.reset(productService);
    }

    @Test
    void whenProductFound_thenReturnProduct() {
        Product savedProduct = Product.builder()
                .skuCode(request.getSkuCode())
                .name(request.getName())
                .amount(request.getAmount())
                .description(request.getDescription())
                .build();

        when(productService.saveProduct(any(ProductRequest.class)))
                .thenReturn(Mono.just(savedProduct));

        try {
            mockMvc.perform(post("/api/v1/products")
                            .contentType("application/json")
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.skuCode").value(savedProduct.getSkuCode()))
                    .andExpect(jsonPath("$.name").value(savedProduct.getName()))
                    .andExpect(jsonPath("$.amount").value(savedProduct.getAmount()))
                    .andExpect(jsonPath("$.description").value(savedProduct.getDescription()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Test
    void getAllProducts() {}

    @Test
    void getProductById() {}

    @Test
    void updateProduct() {}

    @Test
    void deleteProduct() {}
}
