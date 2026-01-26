package com.example.ss.controller;

import com.example.ss.event.AdEvent;
import com.example.ss.kafka.AdEventProducer;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/track")
public class UserActivityController {

    private final AdEventProducer producer;

    public UserActivityController(AdEventProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/impression")
    public void impression(
            @RequestParam String userId,
            @RequestParam String campaignId,
            @RequestParam String adId
    ) {
        AdEvent event = AdEvent.builder()
                .eventTime(Instant.now())
                .userId(userId)
                .campaignId(campaignId)
                .adId(adId)
                .eventType("impression")
                .cost(0.01)
                .revenue(null)
                .build();

        producer.publish(event);
    }
}
