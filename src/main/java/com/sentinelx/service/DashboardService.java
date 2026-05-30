package com.sentinelx.service;

import com.sentinelx.dto.DashboardStatsDTO;
import com.sentinelx.dto.RecentEventDTO;
import com.sentinelx.entity.SecurityEvent;
import com.sentinelx.repository.SecurityEventRepository;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final SecurityEventRepository securityEventRepository;

    public DashboardService(SecurityEventRepository securityEventRepository) {
        this.securityEventRepository = securityEventRepository;
    }

    public DashboardStatsDTO getDashboardStats() {

        long totalEvents = securityEventRepository.count();

        long highSeverity =
                securityEventRepository.countBySeverity("HIGH");

        long mediumSeverity =
                securityEventRepository.countBySeverity("MEDIUM");

        long lowSeverity =
                securityEventRepository.countBySeverity("LOW");

        return new DashboardStatsDTO(
                totalEvents,
                highSeverity,
                mediumSeverity,
                lowSeverity
        );
    }

    public List<RecentEventDTO> getRecentEvents() {

        List<SecurityEvent> events =
                securityEventRepository.findTop10ByOrderByTimestampDesc();

        return events.stream()
                .map(event -> new RecentEventDTO(
                        event.getId(),
                        event.getEventType(),
                        event.getSeverity()
                ))
                .collect(Collectors.toList());
    }
    public Map<String, Long> getEventTypeStats() {

        List<Object[]> results =
                securityEventRepository.countEventsByType();

        Map<String, Long> stats = new HashMap<>();

        for (Object[] row : results) {

            String eventType = (String) row[0];
            Long count = (Long) row[1];

            stats.put(eventType, count);
        }

        return stats;
    }
    public Map<String, Long> getSeverityDistribution() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("HIGH",
                securityEventRepository.countBySeverity("HIGH"));

        stats.put("MEDIUM",
                securityEventRepository.countBySeverity("MEDIUM"));

        stats.put("LOW",
                securityEventRepository.countBySeverity("LOW"));

        return stats;
    }
}