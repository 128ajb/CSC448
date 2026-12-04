package com.CSC448.Project.service;

import com.CSC448.Project.model.volunteer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class volunteerService {

    private final Path volunteersFile;

    public volunteerService(@Value("${app.data-dir:./data}") String dataDir) {
        Path directory = Paths.get(dataDir);
        this.volunteersFile = directory.resolve("volunteers.txt");

        try {
            Files.createDirectories(directory);

            if (!Files.exists(volunteersFile)) {
                Files.createFile(volunteersFile);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize volunteers file.", e);
        }
    }

    private String encode(String value) {
        return Base64.getEncoder().encodeToString(
            value.getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );
    }

    private String decode(String value) {
        return new String(
            Base64.getDecoder().decode(value),
            java.nio.charset.StandardCharsets.UTF_8
        );
    }

    public List<volunteer> loadVolunteers() {
        List<volunteer> volunteers = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(volunteersFile)) {
                String[] fields = line.split(",", -1);

                if (fields.length != 9) {
                    continue;
                }

                volunteers.add(new volunteer(
                    decode(fields[0]),
                    decode(fields[1]),
                    decode(fields[2]),
                    decode(fields[3]),
                    decode(fields[4]),
                    decode(fields[5]),
                    decode(fields[6]),
                    decode(fields[7]),
                    decode(fields[8])
                ));
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load volunteer applications.", e);
        }

        return volunteers;
    }

    public void saveVolunteers(List<volunteer> volunteers) {
        List<String> lines = new ArrayList<>();

        for (volunteer v : volunteers) {
            lines.add(
                encode(v.getId()) + "," +
                encode(v.getFirstName()) + "," +
                encode(v.getLastName()) + "," +
                encode(v.getEmail()) + "," +
                encode(v.getPhone()) + "," +
                encode(v.getAddress()) + "," +
                encode(v.getDays()) + "," +
                encode(v.getTimes()) + "," +
                encode(v.getSubmittedAt())
            );
        }

        try {
            Files.write(volunteersFile, lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not save volunteer applications.", e);
        }
    }

    public void submitVolunteer(
            String firstName,
            String lastName,
            String email,
            String phone,
            String address,
            String days,
            String times) {

        List<volunteer> volunteers = loadVolunteers();

        volunteer newVolunteer = new volunteer(
            UUID.randomUUID().toString(),
            firstName,
            lastName,
            email,
            phone,
            address,
            days,
            times,
            LocalDateTime.now().toString()
        );

        volunteers.add(newVolunteer);
        saveVolunteers(volunteers);
    }

    public List<volunteer> getAllVolunteers() {
        return loadVolunteers();
    }
}
