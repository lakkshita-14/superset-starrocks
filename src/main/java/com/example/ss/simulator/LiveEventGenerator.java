package com.example.ss.simulator;

import com.example.ss.event.AdEvent;
import com.example.ss.generator.AdEventEnricher;
import com.example.ss.kafka.AdEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class LiveEventGenerator {

    private final AdEventProducer producer;

    @Scheduled(fixedRate = 2000)
    public void generate() {

        String eventType = AdEventEnricher.eventType();

        producer.publish(
                AdEvent.builder()
                        .eventTime(Instant.now())
                        .eventType(eventType)
                        .userId(AdEventEnricher.userId())
                        .campaignId(AdEventEnricher.campaignId())
                        .adId(AdEventEnricher.adId())
                        .device(AdEventEnricher.device())
                        .geo(AdEventEnricher.geo())
                        .requestId(AdEventEnricher.requestId())
                        .cost(eventType.equals("IMPRESSION")
                                ? AdEventEnricher.cost()
                                : null)
                        .revenue(eventType.equals("CONVERSION")
                                ? AdEventEnricher.revenue()
                                : null)
                        .build()
        );
    }
}