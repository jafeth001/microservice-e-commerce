package com.ecommerce.product_service.dtos;

import com.ecommerce.product_service.enums.StockStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {
    private String id;
    private String skuCode;
    private String name;
    private BigDecimal amount;
    private String description;
    private boolean isAvailable;
    private StockStatus stockStatus;
}
