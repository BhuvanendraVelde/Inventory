package com.inventory.service;

import com.inventory.model.ActivityLog;
import com.inventory.repository.ActivityLogRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ActivityLogService {

    private final ActivityLogRepository repository;

    public ActivityLogService(ActivityLogRepository repository) {
        this.repository = repository;
    }

    public void record(String username, String action, String targetType, String targetId, String details) {
        ActivityLog log = new ActivityLog();
        log.setUsername(username);
        log.setAction(action);
        log.setTargetType(targetType);
        log.setTargetId(targetId);
        log.setTimestamp(Instant.now());
        log.setDetails(details);
        repository.save(log);
    }

    public List<ActivityLog> getRecentLogs() {
        return repository.findAll().stream()
                .sorted((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()))
                .limit(50)
                .toList();
    }
}
