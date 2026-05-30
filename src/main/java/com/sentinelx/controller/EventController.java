package com.sentinelx.controller;

import com.sentinelx.entity.SecurityEvent;
import com.sentinelx.repository.SecurityEventRepository;
import com.sentinelx.service.EventQueueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sentinelx.service.SecurityEventService;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventQueueService queueService;
    private final SecurityEventRepository eventRepository;
    private final SecurityEventService securityEventService;

    @PostMapping
    public ResponseEntity<String> receiveEvent(
            @RequestBody SecurityEvent event)
            throws InterruptedException {

        event.setTimestamp(LocalDateTime.now());

        queueService.addEvent(event);

        return ResponseEntity.ok(
                "Event received successfully"
        );
    }

    @GetMapping
    public ResponseEntity<List<SecurityEvent>>
    getAllEvents() {

        return ResponseEntity.ok(
                eventRepository.findAll()
        );
    }
    @GetMapping("/high")
    public ResponseEntity<List<SecurityEvent>>
    getHighSeverityEvents() {

        return ResponseEntity.ok(
                securityEventService.getHighSeverityEvents()
        );
    }
    @GetMapping("/count")
    public ResponseEntity<Long>
    getTotalEvents() {

        return ResponseEntity.ok(
                securityEventService.getTotalEvents()
        );
    }
}