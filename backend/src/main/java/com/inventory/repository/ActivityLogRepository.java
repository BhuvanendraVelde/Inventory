package com.inventory.repository;

import com.inventory.model.ActivityLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ActivityLogRepository extends MongoRepository<ActivityLog, String> {
    List<ActivityLog> findByUsernameOrderByTimestampDesc(String username);
}
