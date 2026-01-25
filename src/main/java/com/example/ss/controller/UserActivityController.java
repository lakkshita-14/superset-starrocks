package com.example.ss.controller;

import com.example.ss.event.AdEvent;
import com.example.ss.kafka.AdEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/track")
public class UserActivityController {

    private final AdEventProducer producer;

    /* ========== IMPRESSION ========== */
    @PostMapping("/impression")
    public void impression(
            @RequestParam String userId,
            @RequestParam String campaignId,
            @RequestParam String adId
    ) {
        producer.publish(
                AdEvent.builder()
                        .eventTime(Instant.now())
                        .eventType("impression")
                        .userId(userId)
                        .sessionId(UUID.randomUUID().toString())
                        .campaignId(campaignId)
                        .adId(adId)
                        .impressionId(UUID.randomUUID().toString())
                        .build()
        );
    }

    /* ========== CLICK ========== */
    @PostMapping("/click")
    public void click(
            @RequestParam String userId,
            @RequestParam String campaignId,
            @RequestParam String adId,
            @RequestParam String impressionId,
            @RequestParam Double cost
    ) {
        producer.publish(
                AdEvent.builder()
                        .eventTime(Instant.now())
                        .eventType("click")
                        .userId(userId)
                        .sessionId(UUID.randomUUID().toString())
                        .campaignId(campaignId)
                        .adId(adId)
                        .impressionId(impressionId)
                        .clickId(UUID.randomUUID().toString())
                        .cost(cost)
                        .build()
        );
    }

    /* ========== PURCHASE ========== */
    @PostMapping("/purchase")
    public void purchase(
            @RequestParam String userId,
            @RequestParam String campaignId,
            @RequestParam String adId,
            @RequestParam String clickId,
            @RequestParam String orderId,
            @RequestParam Double revenue
    ) {
        producer.publish(
                AdEvent.builder()
                        .eventTime(Instant.now())
                        .eventType("purchase")
                        .userId(userId)
                        .sessionId(UUID.randomUUID().toString())
                        .campaignId(campaignId)
                        .adId(adId)
                        .clickId(clickId)
                        .orderId(orderId)
                        .revenue(revenue)
                        .build()
        );
    }

    /* ========== REFUND ========== */
    @PostMapping("/refund")
    public void refund(
            @RequestParam String userId,
            @RequestParam String orderId,
            @RequestParam Double refundedAmount,
            @RequestParam Boolean returnedFlag
    ) {
        producer.publish(
                AdEvent.builder()
                        .eventTime(Instant.now())
                        .eventType("refund")
                        .userId(userId)
                        .sessionId(UUID.randomUUID().toString())
                        .orderId(orderId)
                        .refundedAmount(refundedAmount)
                        .returnedFlag(returnedFlag)
                        .build()
        );
    }
}
