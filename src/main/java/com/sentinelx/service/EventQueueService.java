package com.sentinelx.service;

import com.sentinelx.entity.SecurityEvent;
import org.springframework.stereotype.Service;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Service
public class EventQueueService {

    private final BlockingQueue<SecurityEvent> queue =
            new LinkedBlockingQueue<>();

    public void addEvent(SecurityEvent event)
            throws InterruptedException {

        queue.put(event);
    }

    public SecurityEvent takeEvent()
            throws InterruptedException {

        return queue.take();
    }
}