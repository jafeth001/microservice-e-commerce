package com.ecommerce.inventory_service.repository;

import com.ecommerce.inventory_service.modules.Inventory;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface InventoryRepository extends ReactiveMongoRepository<Inventory, String> {
    Mono<Inventory> findBySkuCode(String skuCode);
}
