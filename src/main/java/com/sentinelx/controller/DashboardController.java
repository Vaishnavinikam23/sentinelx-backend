package com.sentinelx.controller;

import com.sentinelx.dto.DashboardStatsDTO;
import com.sentinelx.dto.RecentEventDTO;
import com.sentinelx.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/stats")
    public DashboardStatsDTO getDashboardStats() {
        return dashboardService.getDashboardStats();
    }

    @GetMapping("/recent")
    public List<RecentEventDTO> getRecentEvents() {
        return dashboardService.getRecentEvents();
    }
    @GetMapping("/event-types")
    public Map<String, Long> getEventTypeStats() {
        return dashboardService.getEventTypeStats();
    }
    @GetMapping("/severity-distribution")
    public Map<String, Long> getSeverityDistribution() {
        return dashboardService.getSeverityDistribution();
    }
}