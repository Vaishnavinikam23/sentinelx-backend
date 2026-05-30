package com.sentinelx.dto;

public class AlertMessage {

    private String eventType;
    private String severity;

    public AlertMessage() {
    }

    public AlertMessage(String eventType, String severity) {
        this.eventType = eventType;
        this.severity = severity;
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