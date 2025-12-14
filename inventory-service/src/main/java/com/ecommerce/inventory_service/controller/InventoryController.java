package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.dtos.APIResponse;
import com.ecommerce.inventory_service.dtos.InventoryRequest;
import com.ecommerce.inventory_service.service.InventoryService;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryservice;

    @PostMapping(consumes = MediaType.APPLICATION_JSON, produces = MediaType.APPLICATION_JSON)
    public Mono<APIResponse> saveInventory(@RequestBody InventoryRequest inventoryRequest) {
        return inventoryservice.saveInventory(inventoryRequest);
    }

    @GetMapping(value = "/{inventoryId}", produces = MediaType.APPLICATION_JSON)
    public Mono<APIResponse> getInventoryById(@PathVariable String inventoryId) {
        return inventoryservice.getInventoryById(inventoryId);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON)
    public Flux<APIResponse> getInventories() {
        return inventoryservice.getInventories();
    }
}
