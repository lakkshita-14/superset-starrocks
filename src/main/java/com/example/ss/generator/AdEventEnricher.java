package com.example.ss.generator;

import com.github.javafaker.Faker;

import java.util.UUID;

public final class AdEventEnricher {

    private static final Faker faker = new Faker();

    private AdEventEnricher() {}

    // ---- identity ----

    public static String userId() {
        return "user_" + faker.number().numberBetween(1, 1_000_000);
    }

    public static String campaignId() {
        return "camp_" + faker.number().numberBetween(1, 50);
    }

    public static String adId() {
        return "ad_" + faker.number().numberBetween(1, 5_000);
    }

    // ---- enrichment ----

    public static String device() {
        return faker.options().option(
                "mobile", "mobile", "mobile",
                "desktop", "desktop",
                "tablet",
                "ctv"
        );
    }

    public static String geo() {
        return faker.options().option("US", "IN", "DE", "SG", "GB", "CA", "AU");
    }

    public static String requestId() {
        return UUID.randomUUID().toString();
    }
    // ---------- economics ----------

    public static double cost() {
        return 0.01;
    }

    public static double revenue() {
        return faker.number().randomDouble(2, 1, 20);
    }

    public static String eventType() {
        int r = faker.number().numberBetween(1, 100);
        if (r <= 85) return "IMPRESSION";
        if (r <= 97) return "CLICK";
        return "CONVERSION";
    }
}
