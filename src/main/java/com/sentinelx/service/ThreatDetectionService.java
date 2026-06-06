package com.sentinelx.service;

import com.sentinelx.entity.Alert;
import com.sentinelx.entity.SecurityEvent;
import com.sentinelx.repository.AlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class ThreatDetectionService {

    private final AlertRepository alertRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final ConcurrentHashMap<String, Integer>
            failedLoginTracker = new ConcurrentHashMap<>();

    public void analyzeEvent(SecurityEvent event) {

        if ("FAILED_LOGIN".equals(event.getEventType())) {

            String ip = event.getSourceIp();

            failedLoginTracker.merge(ip, 1, Integer::sum);

            int attempts = failedLoginTracker.get(ip);

            if (attempts >= 5) {

                Alert alert = new Alert();

                alert.setAlertType("BRUTE_FORCE_ATTACK");
                alert.setSeverity("HIGH");
                alert.setSourceIp(ip);

                alert.setDescription(
                        "Multiple failed login attempts detected"
                );

                alert.setCreatedAt(LocalDateTime.now());

                alertRepository.save(alert);
                messagingTemplate.convertAndSend(
                        "/topic/alerts",
                        alert
                );

                System.out.println(
                        "ALERT GENERATED for IP: " + ip
                );

                failedLoginTracker.put(ip, 0);
            }
        }
        if ("SUSPICIOUS_PROCESS".equals(event.getEventType())) {

            Alert alert = new Alert();

            alert.setAlertType("SUSPICIOUS_PROCESS");
            alert.setSeverity("HIGH");
            alert.setSourceIp(event.getSourceIp());

            alert.setDescription(
                    event.getMessage()
            );

            alert.setCreatedAt(LocalDateTime.now());

            alertRepository.save(alert);

            messagingTemplate.convertAndSend(
                    "/topic/alerts",
                    alert
            );

            System.out.println(
                    "SUSPICIOUS PROCESS ALERT GENERATED"
            );
        }
    }
}