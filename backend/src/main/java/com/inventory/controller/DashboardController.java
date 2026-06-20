package com.inventory.controller;

import com.inventory.model.Product;
import com.inventory.model.Sale;
import com.inventory.model.Supplier;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.SaleRepository;
import com.inventory.repository.SupplierRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;
    private final SupplierRepository supplierRepository;

    public DashboardController(ProductRepository productRepository, SaleRepository saleRepository, SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.saleRepository = saleRepository;
        this.supplierRepository = supplierRepository;
    }

    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_STAFF')")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getDashboardMetrics() {
        long totalProducts = productRepository.count();
        long totalSuppliers = supplierRepository.count();
        double totalSales = saleRepository.findAll().stream().mapToDouble(Sale::getTotalAmount).sum();
        List<Product> lowStock = productRepository.findByQuantityLessThan(5);
        List<Sale> sales = saleRepository.findAll();

        List<Product> allProducts = productRepository.findAll();
        List<Product> lowStockProducts = allProducts.stream()
                .filter(product -> product.getQuantity() <= product.getMinStockThreshold())
                .toList();

        Map<String, Object> response = new HashMap<>();
        response.put("totalProducts", totalProducts);
        response.put("totalSuppliers", totalSuppliers);
        response.put("totalSales", totalSales);
        response.put("lowStockProducts", lowStockProducts);
        response.put("reorderSuggestions", lowStockProducts.stream().map(Product::getName).toList());
        response.put("recentSales", sales.stream().sorted((a,b) -> b.getSaleDate().compareTo(a.getSaleDate())).limit(5).collect(Collectors.toList()));
        response.put("salesTrend", buildSalesTrend(sales));
        response.put("inventoryDistribution", buildInventoryDistribution(allProducts));
        return ResponseEntity.ok(response);
    }

    private Map<String, Double> buildSalesTrend(List<Sale> sales) {
        Map<String, Double> trend = new HashMap<>();
        LocalDate now = LocalDate.now();
        for (int i = 0; i < 7; i++) {
            LocalDate date = now.minusDays(i);
            double dailyTotal = sales.stream()
                    .filter(s -> Instant.ofEpochMilli(s.getSaleDate().toEpochMilli()).atZone(ZoneOffset.UTC).toLocalDate().equals(date))
                    .mapToDouble(Sale::getTotalAmount)
                    .sum();
            trend.put(date.toString(), dailyTotal);
        }
        return trend;
    }

    private Map<String, Long> buildInventoryDistribution(List<Product> products) {
        Map<String, Long> distribution = new HashMap<>();
        products.forEach(product -> distribution.merge(product.getCategory(), 1L, Long::sum));
        return distribution;
    }
}
