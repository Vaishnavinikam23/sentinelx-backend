package com.sentinelx.service;

import com.sentinelx.entity.SecurityEvent;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import com.sentinelx.dto.AlertMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
@Service
@RequiredArgsConstructor
public class ThreatSimulatorService {

    private final EventQueueService queueService;
    private final SimpMessagingTemplate messagingTemplate;
    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    private final Random random = new Random();

    private final String[] eventTypes = {
            "FAILED_LOGIN",
            "PORT_SCAN",
            "TRAFFIC_SPIKE",
            "MALWARE_ACTIVITY"
    };

    private final String[] ips = {
            "192.168.1.10",
            "192.168.1.11",
            "10.0.0.5",
            "172.16.0.3"
    };

    @PostConstruct
    public void startSimulation() {

        scheduler.scheduleAtFixedRate(() -> {

            try {

                SecurityEvent event =
                        new SecurityEvent();

                event.setEventType(
                        eventTypes[
                                random.nextInt(
                                        eventTypes.length
                                )
                                ]
                );

                event.setSourceIp(
                        ips[
                                random.nextInt(
                                        ips.length
                                )
                                ]
                );

                event.setSeverity("MEDIUM");

                event.setMessage(
                        "Simulated security event"
                );

                event.setTimestamp(
                        LocalDateTime.now()
                );

                queueService.addEvent(event);
                messagingTemplate.convertAndSend(
                        "/topic/alerts",
                        new AlertMessage(
                                event.getEventType(),
                                event.getSeverity()
                        )
                );
                System.out.println(
                        "SIMULATED EVENT: "
                                + event.getEventType()
                );

            } catch (Exception e) {

                e.printStackTrace();
            }

        }, 0, 5, TimeUnit.SECONDS);
    }
}