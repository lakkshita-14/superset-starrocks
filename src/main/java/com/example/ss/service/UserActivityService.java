package com.example.ss.service;

import com.example.ss.model.UserActivity;
import com.example.ss.repository.UserActivityRepository;
import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserActivityService {

    private final UserActivityRepository repository;
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public UserActivityService(UserActivityRepository repository) {
        this.repository = repository;
    }

    public void uploadCsv(MultipartFile file) throws Exception {
        List<UserActivity> activities = new ArrayList<>();

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(file.getInputStream()))) {

            reader.readNext(); // Skip header row
            String[] line;

            while ((line = reader.readNext()) != null) {
                UserActivity activity = new UserActivity();
                activity.setUserId(line[0]);
                activity.setEventType(line[1]);
                activity.setEventTimestamp(
                        LocalDateTime.parse(line[2], formatter));
                activity.setPageUrl(line[3]);
                activity.setSessionDuration(Integer.parseInt(line[4]));
                activity.setDeviceType(line[5]);

                activities.add(activity);
            }
        }

        repository.batchInsert(activities);
    }
}
