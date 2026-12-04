package com.CSC448.Project.service;

import com.CSC448.Project.model.contact;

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
public class contactService {

    private final Path contactsFile;

    public contactService(@Value("${app.data-dir:./data}") String dataDir) {
        Path directory = Paths.get(dataDir);
        this.contactsFile = directory.resolve("contacts.txt");

        try {
            Files.createDirectories(directory);

            if (!Files.exists(contactsFile)) {
                Files.createFile(contactsFile);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize contacts file.", e);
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

    public List<contact> loadContacts() {
        List<contact> contacts = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(contactsFile)) {
                String[] fields = line.split(",", -1);

                if (fields.length != 7) {
                    continue;
                }

                contacts.add(new contact(
                    decode(fields[0]),
                    decode(fields[1]),
                    decode(fields[2]),
                    decode(fields[3]),
                    decode(fields[4]),
                    decode(fields[5]),
                    decode(fields[6])
                ));
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load contact submissions.", e);
        }

        return contacts;
    }

    public void saveContacts(List<contact> contacts) {
        List<String> lines = new ArrayList<>();

        for (contact c : contacts) {
            lines.add(
                encode(c.getId()) + "," +
                encode(c.getFirstName()) + "," +
                encode(c.getLastName()) + "," +
                encode(c.getEmail()) + "," +
                encode(c.getPhone()) + "," +
                encode(c.getMessage()) + "," +
                encode(c.getSubmittedAt())
            );
        }

        try {
            Files.write(contactsFile, lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not save contact submissions.", e);
        }
    }

    public void submitContact(
            String firstName,
            String lastName,
            String email,
            String phone,
            String message) {

        List<contact> contacts = loadContacts();

        contact newContact = new contact(
            UUID.randomUUID().toString(),
            firstName,
            lastName,
            email,
            phone,
            message,
            LocalDateTime.now().toString()
        );

        contacts.add(newContact);
        saveContacts(contacts);
    }

    public List<contact> getAllContacts() {
        return loadContacts();
    }
}