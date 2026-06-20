package com.inventory.controller;

import com.inventory.dto.InventoryActionRequest;
import com.inventory.model.Product;
import com.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_STAFF')")
    @PostMapping("/stock-in")
    public ResponseEntity<Product> stockIn(@Valid @RequestBody InventoryActionRequest request, Authentication authentication) {
        return ResponseEntity.ok(inventoryService.stockIn(request.getProductId(), request.getQuantityChange(), authentication.getName()));
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_STAFF')")
    @PostMapping("/stock-out")
    public ResponseEntity<Product> stockOut(@Valid @RequestBody InventoryActionRequest request, Authentication authentication) {
        return ResponseEntity.ok(inventoryService.stockOut(request.getProductId(), request.getQuantityChange(), authentication.getName()));
    }
}
