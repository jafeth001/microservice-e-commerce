package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.dtos.APIResponse;
import com.ecommerce.inventory_service.dtos.InventoryRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface InventoryService {
    Mono<APIResponse> saveInventory(InventoryRequest inventoryRequest);

    Mono<APIResponse> getInventoryById(String inventoryId);

    Flux<APIResponse> getInventories();
}
