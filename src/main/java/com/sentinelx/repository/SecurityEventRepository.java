package com.sentinelx.repository;

import com.sentinelx.entity.SecurityEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
public interface SecurityEventRepository extends JpaRepository<SecurityEvent, Long> {

    List<SecurityEvent> findBySeverity(String severity);

    long countBySeverity(String severity);

    List<SecurityEvent> findTop10ByOrderByTimestampDesc();

    @Query("SELECT e.eventType, COUNT(e) FROM SecurityEvent e GROUP BY e.eventType")
    List<Object[]> countEventsByType();
}