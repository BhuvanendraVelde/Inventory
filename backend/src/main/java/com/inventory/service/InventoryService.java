package com.inventory.service;

import com.inventory.exception.ResourceNotFoundException;
import com.inventory.model.ActionType;
import com.inventory.model.InventoryHistory;
import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class InventoryService {

    private final ProductRepository productRepository;
    private final InventoryHistoryService historyService;
    private final NotificationService notificationService;

    public InventoryService(ProductRepository productRepository, InventoryHistoryService historyService, NotificationService notificationService) {
        this.productRepository = productRepository;
        this.historyService = historyService;
        this.notificationService = notificationService;
    }

    public Product stockIn(String productId, int quantity, String performedBy) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        product.setQuantity(product.getQuantity() + quantity);
        Product saved = productRepository.save(product);
        historyService.saveHistory(createHistory(product, ActionType.STOCK_IN, quantity, performedBy));
        notifyLowStockIfNeeded(saved);
        return saved;
    }

    public Product stockOut(String productId, int quantity, String performedBy) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        int newQuantity = product.getQuantity() - quantity;
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Insufficient quantity for stock out");
        }
        product.setQuantity(newQuantity);
        Product saved = productRepository.save(product);
        historyService.saveHistory(createHistory(product, ActionType.STOCK_OUT, -quantity, performedBy));
        notifyLowStockIfNeeded(saved);
        return saved;
    }

    private void notifyLowStockIfNeeded(Product product) {
        if (product.getQuantity() <= product.getMinStockThreshold()) {
            try {
                notificationService.sendLowStockAlert("inventory-alerts@inventory.com", List.of(product));
            } catch (Exception ignored) {
                // Swallow notification errors to avoid breaking inventory flow
            }
        }
    }

    private InventoryHistory createHistory(Product product, ActionType actionType, int quantity, String performedBy) {
        InventoryHistory history = new InventoryHistory();
        history.setProductId(product.getId());
        history.setProductName(product.getName());
        history.setActionDate(Instant.now());
        history.setActionType(actionType);
        history.setQuantityChange(quantity);
        history.setPerformedBy(performedBy);
        history.setNotes(actionType.name());
        return history;
    }
}
