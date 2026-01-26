package com.example.ss.event;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class AdEvent {
    private Instant eventTime;

    private String userId;
    private String campaignId;
    private String adId;

    private String eventType; // impression | click | purchase | refund

    private Double cost;      // advertiser cost
    private Double revenue;   // platform revenue

    // optional but realistic extensions
    private String device;
    private String geo;
    private String requestId;
}

