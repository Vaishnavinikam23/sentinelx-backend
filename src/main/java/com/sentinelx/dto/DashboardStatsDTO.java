package com.sentinelx.dto;

public class DashboardStatsDTO {

    private long totalEvents;
    private long highSeverity;
    private long mediumSeverity;
    private long lowSeverity;

    public DashboardStatsDTO() {
    }

    public DashboardStatsDTO(long totalEvents,
                             long highSeverity,
                             long mediumSeverity,
                             long lowSeverity) {
        this.totalEvents = totalEvents;
        this.highSeverity = highSeverity;
        this.mediumSeverity = mediumSeverity;
        this.lowSeverity = lowSeverity;
    }

    public long getTotalEvents() {
        return totalEvents;
    }

    public void setTotalEvents(long totalEvents) {
        this.totalEvents = totalEvents;
    }

    public long getHighSeverity() {
        return highSeverity;
    }

    public void setHighSeverity(long highSeverity) {
        this.highSeverity = highSeverity;
    }

    public long getMediumSeverity() {
        return mediumSeverity;
    }

    public void setMediumSeverity(long mediumSeverity) {
        this.mediumSeverity = mediumSeverity;
    }

    public long getLowSeverity() {
        return lowSeverity;
    }

    public void setLowSeverity(long lowSeverity) {
        this.lowSeverity = lowSeverity;
    }
}