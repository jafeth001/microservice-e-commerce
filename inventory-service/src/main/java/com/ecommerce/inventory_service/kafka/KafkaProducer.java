package com.ecommerce.inventory_service.kafka;

import com.ecommerce.inventory_service.dtos.InventoryResponse;
import com.ecommerce.inventory_service.dtos.ProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaProducer {

    private final KafkaTemplate<String, ProductResponse> kafkaTemplate;

    public void sendMessage(InventoryResponse inventoryResponse) {
        log.info("Message sent ===> {}", inventoryResponse);
        Message<InventoryResponse> message = MessageBuilder
                .withPayload(inventoryResponse)
                .setHeader(KafkaHeaders.TOPIC, "inventory-events")
                .build();
        kafkaTemplate.send(message);
    }

}
