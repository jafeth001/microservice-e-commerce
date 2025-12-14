package com.ecommerce.product_service.kafka;

import com.ecommerce.product_service.dtos.InventoryResponse;
import com.ecommerce.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaConsumer {

    private final ProductRepository productRepository;
    @KafkaListener(
            topics = "${spring.kafka.topic.name}",
            groupId = "${spring.kafka.consumer.group-id}"
    )
    public void kafkaConsumer(InventoryResponse inventoryResponse) {
        try {
            log.info("Message received ===> {}", inventoryResponse);

            productRepository.findBySkuCode(inventoryResponse.getSkuCode())
                    .switchIfEmpty(Mono.error(new RuntimeException("Product not found for SKU: " + inventoryResponse.getSkuCode())))
                    .flatMap(product -> {
                        product.setStock_status(inventoryResponse.getStockStatus());
                        log.info("Updating product ===> {}", product);
                        return productRepository.save(product);
                    })
                    .subscribe();
        } catch (Exception e) {
            log.error("Error processing inventory update: ", e);
            throw new RuntimeException(e);
        }
    }


}

