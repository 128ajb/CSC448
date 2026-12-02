
package com.CSC448.Project.service;

import com.CSC448.Project.model.user;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class userService {

    private final BCryptPasswordEncoder passwordEncoder;
    private final Path usersFile;

    public userService(
            @Value("${app.data-dir:./data}") String dataDirectory) {

        this.passwordEncoder = new BCryptPasswordEncoder();

        Path directory = Paths.get(dataDirectory);
        this.usersFile = directory.resolve("users.txt");

        try {
            Files.createDirectories(directory);

            if (!Files.exists(usersFile)) {
                Files.createFile(usersFile);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize user storage.", e);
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

    private List<user> loadUsers() {
        List<user> users = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(usersFile)) {
                String[] fields = line.split(",", -1);

                if (fields.length == 5) {
                    users.add(new user(
                        decode(fields[0]),
                        decode(fields[1]),
                        decode(fields[2]),
                        decode(fields[3]),
                        decode(fields[4])
                    ));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load users.", e);
        }

        return users;
    }

    private void saveUsers(List<user> users) {
        List<String> lines = new ArrayList<>();

        for (user currentUser : users) {
            lines.add(
                encode(currentUser.getId()) + "," +
                encode(currentUser.getFirstName()) + "," +
                encode(currentUser.getLastName()) + "," +
                encode(currentUser.getEmail()) + "," +
                encode(currentUser.getPasswordHash())
            );
        }

        try {
            Files.write(usersFile, lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not save users.", e);
        }
    }

    public user registerUser(String firstName, String lastName,
                             String email, String password) {

        List<user> users = loadUsers();

        for (user currentUser : users) {
            if (currentUser.getEmail().equalsIgnoreCase(email)) {
                throw new IllegalArgumentException(
                    "An account with that email already exists."
                );
            }
        }

        String passwordHash = passwordEncoder.encode(password);

        user newUser = new user(
            UUID.randomUUID().toString(),
            firstName,
            lastName,
            email,
            passwordHash
        );

        users.add(newUser);
        saveUsers(users);

        return newUser;
    }

    public user findByEmail(String email) {
        for (user currentUser : loadUsers()) {
            if (currentUser.getEmail().equalsIgnoreCase(email)) {
                return currentUser;
            }
        }

        return null;
    }
public user findById(String id) {
    for (user currentUser : loadUsers()) {
        if (currentUser.getId().equals(id)) {
            return currentUser;
        }
    }

    return null;
}
    public boolean checkPassword(String rawPassword, String passwordHash) {
        return passwordEncoder.matches(rawPassword, passwordHash);
    }
}
