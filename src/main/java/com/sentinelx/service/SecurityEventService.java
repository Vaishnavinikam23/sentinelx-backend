package com.sentinelx.service;

import com.sentinelx.entity.SecurityEvent;
import com.sentinelx.repository.SecurityEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SecurityEventService {

    private final SecurityEventRepository securityEventRepository;

    public List<SecurityEvent> getAllEvents() {
        return securityEventRepository.findAll();
    }

    public List<SecurityEvent> getHighSeverityEvents() {
        return securityEventRepository.findBySeverity("HIGH");
    }

    public long getTotalEvents() {
        return securityEventRepository.count();
    }
}