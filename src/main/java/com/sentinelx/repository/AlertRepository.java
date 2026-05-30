package com.sentinelx.repository;

import com.sentinelx.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository
        extends JpaRepository<Alert, Long> {
}