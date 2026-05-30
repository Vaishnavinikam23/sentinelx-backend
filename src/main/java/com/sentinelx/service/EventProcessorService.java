package com.sentinelx.service;

import com.sentinelx.entity.SecurityEvent;
import com.sentinelx.repository.SecurityEventRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
@RequiredArgsConstructor
public class EventProcessorService {

    private final EventQueueService queueService;
    private final SecurityEventRepository eventRepository;
    private final ThreatDetectionService threatDetectionService;

    private final ExecutorService executorService =
            Executors.newFixedThreadPool(5);

    @PostConstruct
    public void startProcessing() {

        for (int i = 0; i < 5; i++) {

            executorService.submit(() -> {

                while (true) {

                    try {

                        SecurityEvent event =
                                queueService.takeEvent();

                        processEvent(event);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void processEvent(SecurityEvent event) {

        eventRepository.save(event);
        threatDetectionService.analyzeEvent(event);
        System.out.println(
                "Processed by: "
                        + Thread.currentThread().getName()
        );
    }
}