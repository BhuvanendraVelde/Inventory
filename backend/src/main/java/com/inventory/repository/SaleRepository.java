package com.inventory.repository;

import com.inventory.model.Sale;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.Instant;
import java.util.List;

public interface SaleRepository extends MongoRepository<Sale, String> {
    List<Sale> findBySaleDateBetween(Instant from, Instant to);
}
