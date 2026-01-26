package com.example.ss.simulator;

import com.example.ss.event.AdEvent;
import com.example.ss.generator.AdEventEnricher;
import com.example.ss.kafka.AdEventProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Component
@RequiredArgsConstructor
public class BootstrapEventGenerator {

    private final AdEventProducer producer;

    private static final Path MARKER =
            Paths.get(System.getProperty("user.home"), ".adtech_bootstrap_done");

    @EventListener(ApplicationReadyEvent.class)
    public void bootstrap() throws Exception {

        if (Files.exists(MARKER)) return;

        Instant now = Instant.now();

        for (int d = 30; d >= 1; d--) {
            Instant day = now.minus(d, ChronoUnit.DAYS);

            for (int i = 0; i < 500; i++) {

                String eventType = AdEventEnricher.eventType();

                producer.publish(
                        AdEvent.builder()
                                .eventTime(day.plusSeconds(i * 60))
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

        Files.createFile(MARKER);
        System.out.println("✅ 30-day historical data bootstrapped");
    }
}
