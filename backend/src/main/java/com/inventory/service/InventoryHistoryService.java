package com.inventory.service;

import com.inventory.model.InventoryHistory;
import com.inventory.repository.InventoryHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryHistoryService {

    private final InventoryHistoryRepository repository;

    public InventoryHistoryService(InventoryHistoryRepository repository) {
        this.repository = repository;
    }

    public InventoryHistory saveHistory(InventoryHistory history) {
        return repository.save(history);
    }

    public List<InventoryHistory> getProductHistory(String productId) {
        return repository.findByProductIdOrderByActionDateDesc(productId);
    }
}
