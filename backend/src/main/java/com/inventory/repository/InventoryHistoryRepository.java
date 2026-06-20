package com.inventory.repository;

import com.inventory.model.InventoryHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface InventoryHistoryRepository extends MongoRepository<InventoryHistory, String> {
    List<InventoryHistory> findByProductIdOrderByActionDateDesc(String productId);
}
