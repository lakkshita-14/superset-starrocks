package com.example.ss.repository;

import com.example.ss.model.UserActivity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class UserActivityRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserActivityRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void batchInsert(List<UserActivity> activities) {
        String sql = "INSERT INTO user_activities (user_id, event_type, " +
                "event_timestamp, page_url, session_duration, device_type) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        jdbcTemplate.batchUpdate(sql, activities, activities.size(),
                (ps, activity) -> {
                    ps.setString(1, activity.getUserId());
                    ps.setString(2, activity.getEventType());
                    ps.setObject(3, activity.getEventTimestamp());
                    ps.setString(4, activity.getPageUrl());
                    ps.setInt(5, activity.getSessionDuration());
                    ps.setString(6, activity.getDeviceType());
                });
    }
}