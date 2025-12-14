package com.ecommerce.inventory_service.service.IMPL;

import com.ecommerce.inventory_service.dtos.APIResponse;
import com.ecommerce.inventory_service.dtos.InventoryRequest;
import com.ecommerce.inventory_service.dtos.InventoryResponse;
import com.ecommerce.inventory_service.dtos.ProductResponse;
import com.ecommerce.inventory_service.exception.ResourceNotFoundException;
import com.ecommerce.inventory_service.kafka.KafkaProducer;
import com.ecommerce.inventory_service.modules.Inventory;
import com.ecommerce.inventory_service.repository.InventoryRepository;
import com.ecommerce.inventory_service.service.InventoryService;
import com.ecommerce.product_service.enums.StockStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class InventoryServiceIMPL implements InventoryService {
    private final InventoryRepository inventoryRepository;
    private final KafkaProducer kafkaProducer;
    private final WebClient webClient;
    private final ObjectMapper mapper;

    @Override
    public Mono<APIResponse> saveInventory(InventoryRequest inventoryRequest) {
        return webClient.get()
                .uri("http://localhost:8081/api/v1/products/{skuCode}", inventoryRequest.getSkuCode())
                .retrieve()
                .onStatus(
                        status -> status.value() == 404,
                        response -> Mono.error(new ResourceNotFoundException(
                                "Product not found with skuCode " + inventoryRequest.getSkuCode()
                        ))
                )
                .bodyToMono(APIResponse.class)
                .flatMap(wrapper -> {
                    ProductResponse productResponse = mapper.convertValue(wrapper.getObject(), ProductResponse.class);
                    log.info("productResponse ===> {}", productResponse);

                    // Check if inventory already exists
                    return inventoryRepository.findBySkuCode(productResponse.getSkuCode())
                            .flatMap(existingInventory -> {
                                // Update existing inventory
                                existingInventory.setQuantity(inventoryRequest.getQuantity());
                                existingInventory.setSkuCode(productResponse.getSkuCode());

                                return inventoryRepository.save(existingInventory);
                            })
                            .switchIfEmpty(
                                    Mono.defer(() -> {

                                        Inventory newInventory = Inventory.builder()
                                                .skuCode(productResponse.getSkuCode())
                                                .quantity(inventoryRequest.getQuantity())
                                                .build();

                                        return inventoryRepository.save(newInventory);
                                    })


                            );

                })
                .map(savedInventory -> {
                            InventoryResponse inventoryResponse = getInventoryResponse(savedInventory);

                            //  Send inventory response to kafka
                            kafkaProducer.sendMessage(inventoryResponse);

                            return getApiResponse(inventoryResponse);
                        }

                );
    }


    @Override
    public Mono<APIResponse> getInventoryById(String inventoryId) {
        return inventoryRepository.findById(inventoryId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Inventory not found with id " + inventoryId)))
                .map(savedInventory -> {
                            InventoryResponse inventoryResponse = getInventoryResponse(savedInventory);
                            return getApiResponse(inventoryResponse);
                        }

                );
    }

    @Override
    public Flux<APIResponse> getInventories() {
        return inventoryRepository.findAll()
                .switchIfEmpty(Flux.error(new ResourceNotFoundException("No inventories found")))
                .map(savedInventory -> {
                    InventoryResponse inventoryResponse = getInventoryResponse(savedInventory);
                    return getApiResponse(inventoryResponse);
                });
    }

    private static APIResponse getApiResponse(InventoryResponse inventoryResponse) {
        return APIResponse.builder()
                .valid(true)
                .object(inventoryResponse)
                .error(null)
                .build();
    }

    private static InventoryResponse getInventoryResponse(Inventory savedInventory) {
        return InventoryResponse.builder()
                .id(savedInventory.getId())
                .skuCode(savedInventory.getSkuCode())
                .quantity(savedInventory.getQuantity())
                .stockStatus(savedInventory.getQuantity() > 10 ? StockStatus.IN_STOCK : savedInventory.getQuantity() > 0 ? StockStatus.LOW_STOCK : StockStatus.OUT_OF_STOCK)
                .build();
    }


}
