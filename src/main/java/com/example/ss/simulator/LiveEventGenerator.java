package com.example.ss.simulator;

import com.example.ss.event.AdEvent;
import com.example.ss.kafka.AdEventProducer;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Random;

@Component
public class LiveEventGenerator {

    private final AdEventProducer producer;
    private final Random random = new Random();

    public LiveEventGenerator(AdEventProducer producer) {
        this.producer = producer;
    }

    @Scheduled(fixedRate = 5000)
    public void emit() {
        producer.publish(
                new AdEvent(
                        Instant.now(),
                        "user-" + random.nextInt(1000),
                        "camp-" + random.nextInt(10),
                        "ad-" + random.nextInt(50),
                        random.nextBoolean() ? "impression" : "click",
                        0.01,
                        null
                )
        );
    }
}
