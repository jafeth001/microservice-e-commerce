package com.ecommerce.inventory_service.dtos;

import com.ecommerce.product_service.enums.StockStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InventoryResponse {
    private String id;
    private String skuCode;
    private int quantity;
    private StockStatus stockStatus;
}
