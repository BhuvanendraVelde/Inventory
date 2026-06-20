package com.inventory.repository;

import com.inventory.model.Supplier;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SupplierRepository extends MongoRepository<Supplier, String> {
    Optional<Supplier> findBySupplierId(String supplierId);
}
