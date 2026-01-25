package com.example.ss.event;

import java.time.Instant;

public class AdEvent {

    private Instant eventTime;
    private String userId;
    private String campaignId;
    private String adId;
    private String eventType;   // impression | click | purchase | refund
    private Double cost;
    private Double revenue;

    public AdEvent() {}

    public AdEvent(
            Instant eventTime,
            String userId,
            String campaignId,
            String adId,
            String eventType,
            Double cost,
            Double revenue
    ) {
        this.eventTime = eventTime;
        this.userId = userId;
        this.campaignId = campaignId;
        this.adId = adId;
        this.eventType = eventType;
        this.cost = cost;
        this.revenue = revenue;
    }

    public Instant getEventTime() { return eventTime; }
    public String getUserId() { return userId; }
    public String getCampaignId() { return campaignId; }
    public String getAdId() { return adId; }
    public String getEventType() { return eventType; }
    public Double getCost() { return cost; }
    public Double getRevenue() { return revenue; }
}
