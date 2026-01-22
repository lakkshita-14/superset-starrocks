package com.example.ss.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserActivity {
    private String userId;
    private String eventType;
    private LocalDateTime eventTimestamp;
    private String pageUrl;
    private Integer sessionDuration;
    private String deviceType;
}
