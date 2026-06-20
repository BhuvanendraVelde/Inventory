package com.inventory.controller;

import com.inventory.model.Sale;
import com.inventory.service.SalesService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    private final SalesService salesService;

    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_STAFF')")
    @PostMapping
    public ResponseEntity<Sale> recordSale(@Valid @RequestBody Sale sale, Authentication authentication) {
        return ResponseEntity.ok(salesService.recordSale(sale, authentication.getName()));
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_STAFF')")
    @GetMapping
    public ResponseEntity<List<Sale>> getSalesHistory() {
        return ResponseEntity.ok(salesService.getSalesHistory());
    }
}
