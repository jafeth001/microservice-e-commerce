package com.ecommerce.product_service.models;

import com.ecommerce.product_service.enums.StockStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Product")
public class Product {
    @Id
    private String id;
    private String skuCode;
    private String name;
    private BigDecimal amount;
    private String description;
    private StockStatus stock_status;

}
