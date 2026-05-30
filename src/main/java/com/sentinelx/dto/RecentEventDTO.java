package com.sentinelx.dto;

public class RecentEventDTO {

    private Long id;
    private String eventType;
    private String severity;

    public RecentEventDTO() {
    }

    public RecentEventDTO(Long id, String eventType, String severity) {
        this.id = id;
        this.eventType = eventType;
        this.severity = severity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }
}