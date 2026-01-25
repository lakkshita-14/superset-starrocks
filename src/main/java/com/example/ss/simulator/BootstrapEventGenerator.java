package com.example.ss.simulator;

import com.example.ss.event.AdEvent;
import com.example.ss.kafka.AdEventProducer;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.File;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;

@Component
public class BootstrapEventGenerator {

    private static final String MARKER = "bootstrap.done";
    private final AdEventProducer producer;
    private final Random random = new Random();

    public BootstrapEventGenerator(AdEventProducer producer) {
        this.producer = producer;
    }

    @PostConstruct
    public void generateHistory() throws Exception {
        File marker = new File(MARKER);
        if (marker.exists()) return;

        Instant now = Instant.now();

        for (int d = 30; d >= 1; d--) {
            Instant day = now.minus(d, ChronoUnit.DAYS);

            for (int i = 0; i < 500; i++) {
                producer.publish(
                        new AdEvent(
                                day.plusSeconds(random.nextInt(86400)),
                                "user-" + random.nextInt(1000),
                                "camp-" + random.nextInt(10),
                                "ad-" + random.nextInt(50),
                                "impression",
                                0.01,
                                null
                        )
                );
            }
        }

        marker.createNewFile();
    }
}
