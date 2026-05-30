package com.sentinelx.controller;

import com.sentinelx.dto.AlertMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WebSocketTestController {

    private final SimpMessagingTemplate messagingTemplate;

    @GetMapping("/api/test-alert")
    public String sendAlert() {

        messagingTemplate.convertAndSend(
                "/topic/alerts",
                new AlertMessage(
                        "TEST_ALERT",
                        "HIGH"
                )
        );

        return "Alert Sent";
    }
}