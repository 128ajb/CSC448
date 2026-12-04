package com.CSC448.Project.service;

import com.CSC448.Project.model.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class applicationService {

    @Value("${app.data-dir:./data}")
    private String dataDir;

    private Path getFilePath() {
        return Paths.get(dataDir, "applications.txt");
    }

    private String encode(String value) {
        if (value == null) {
            value = "";
        }

        return Base64.getEncoder().encodeToString(
            value.getBytes(StandardCharsets.UTF_8)
        );
    }

    private String decode(String value) {
        return new String(
            Base64.getDecoder().decode(value),
            StandardCharsets.UTF_8
        );
    }

    public synchronized List<application> loadApplications() {

        List<application> applications = new ArrayList<>();
        Path file = getFilePath();

        if (!Files.exists(file)) {
            return applications;
        }

        try {
            List<String> lines = Files.readAllLines(file);

            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] fields = line.split(",", -1);

                if (fields.length != 8) {
                    continue;
                }

                try {
                    applications.add(new application(
                        decode(fields[0]),
                        decode(fields[1]),
                        decode(fields[2]),
                        decode(fields[3]),
                        decode(fields[4]),
                        decode(fields[5]),
                        decode(fields[6]),
                        decode(fields[7])
                    ));
                } catch (IllegalArgumentException e) {
                    // Skip malformed records.
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not load applications.", e);
        }

        return applications;
    }

    private synchronized void saveApplications(List<application> applications) {

        Path file = getFilePath();

        try {
            Files.createDirectories(file.getParent());

            List<String> lines = new ArrayList<>();

            for (application app : applications) {
                lines.add(
                    encode(app.getId()) + "," +
                    encode(app.getUserId()) + "," +
                    encode(app.getAnimalId()) + "," +
                    encode(app.getPhone()) + "," +
                    encode(app.getAddress()) + "," +
                    encode(app.getReason()) + "," +
                    encode(app.getStatus()) + "," +
                    encode(app.getSubmittedAt())
                );
            }

            Files.write(file, lines);

        } catch (IOException e) {
            throw new RuntimeException("Could not save applications.", e);
        }
    }

    public synchronized application submitApplication(
            String userId,
            String animalId,
            String phone,
            String address,
            String reason) {

        List<application> applications = loadApplications();

        application newApplication = new application(
            UUID.randomUUID().toString(),
            userId,
            animalId,
            phone,
            address,
            reason,
            "PENDING",
            LocalDateTime.now().toString()
        );

        applications.add(newApplication);
        saveApplications(applications);

        return newApplication;
    }

    public List<application> getAllApplications() {
        return loadApplications();
    }
    public List<application> getApplicationsByUser(String userId) {
    List<application> userApplications = new ArrayList<>();

    for (application app : loadApplications()) {
        if (app.getUserId().equals(userId)) {
            userApplications.add(app);
        }
    }

    return userApplications;
}

    public synchronized boolean updateApplicationStatus(
            String applicationId,
            String status) {

        if (!"PENDING".equals(status) &&
            !"APPROVED".equals(status) &&
            !"REJECTED".equals(status)) {
            throw new IllegalArgumentException("Invalid application status.");
        }

        List<application> applications = loadApplications();

        for (application app : applications) {
            if (app.getId().equals(applicationId)) {
                app.setStatus(status);
                saveApplications(applications);
                return true;
            }
        }

        return false;
    }
}