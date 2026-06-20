package com.inventory.service;

import com.inventory.exception.ResourceNotFoundException;
import com.inventory.model.ActionType;
import com.inventory.model.InventoryHistory;
import com.inventory.model.Product;
import com.inventory.model.Sale;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class SalesService {

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final InventoryHistoryService historyService;
    private final NotificationService notificationService;

    public SalesService(SaleRepository saleRepository, ProductRepository productRepository, InventoryHistoryService historyService, NotificationService notificationService) {
        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.historyService = historyService;
        this.notificationService = notificationService;
    }

    public Sale recordSale(Sale sale, String performedBy) {
        sale.setSaleDate(Instant.now());
        if (sale.getInvoiceNumber() == null || sale.getInvoiceNumber().isBlank()) {
            sale.setInvoiceNumber("INV-" + System.currentTimeMillis());
        }
        sale.getItems().forEach(item -> {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
            int remaining = product.getQuantity() - item.getQuantity();
            if (remaining < 0) {
                throw new IllegalArgumentException("Insufficient stock for product: " + product.getName());
            }
            product.setQuantity(remaining);
            productRepository.save(product);
            historyService.saveHistory(createHistory(product, ActionType.STOCK_OUT, -item.getQuantity(), performedBy));
            notifyLowStockIfNeeded(product);
        });
        return saleRepository.save(sale);
    }

    private void notifyLowStockIfNeeded(Product product) {
        if (product.getQuantity() <= product.getMinStockThreshold()) {
            try {
                notificationService.sendLowStockAlert("inventory-alerts@inventory.com", List.of(product));
            } catch (Exception ignored) {
                // Notification should not stop sale processing
            }
        }
    }

    private InventoryHistory createHistory(Product product, ActionType actionType, int quantityChange, String performedBy) {
        InventoryHistory history = new InventoryHistory();
        history.setProductId(product.getId());
        history.setProductName(product.getName());
        history.setActionDate(Instant.now());
        history.setActionType(actionType);
        history.setQuantityChange(quantityChange);
        history.setPerformedBy(performedBy);
        history.setNotes(actionType.name());
        return history;
    }

    public List<Sale> getSalesHistory() {
        return saleRepository.findAll();
    }
}
