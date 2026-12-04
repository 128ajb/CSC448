
package com.CSC448.Project.service;

import com.CSC448.Project.model.animal;

import org.springframework.beans.factory.annotation.Value;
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
public class animalService {

    private final Path animalsFile;

    public animalService(
            @Value("${app.data-dir:./data}") String dataDirectory) {

        Path directory = Paths.get(dataDirectory);
        animalsFile = directory.resolve("animals.txt");

        try {
            Files.createDirectories(directory);

            if (!Files.exists(animalsFile)) {
                Files.createFile(animalsFile);
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize animal storage.", e);
        }
    }

    private String encode(String value) {
        if (value == null) {
            value = "";
        }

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

    private List<animal> loadAnimals() {
        List<animal> animals = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(animalsFile)) {
                String[] f = line.split(",", -1);

                if (f.length == 15) {
                    animals.add(new animal(
                        decode(f[0]), decode(f[1]), decode(f[2]),
                        decode(f[3]), decode(f[4]), decode(f[5]),
                        decode(f[6]), decode(f[7]), decode(f[8]),
                        decode(f[9]), decode(f[10]), decode(f[11]),
                        decode(f[12]), decode(f[13]), decode(f[14])
                    ));
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load animals.", e);
        }

        return animals;
    }

    private void saveAnimals(List<animal> animals) {
        List<String> lines = new ArrayList<>();

        for (animal a : animals) {
            lines.add(
                encode(a.getId()) + "," +
                encode(a.getName()) + "," +
                encode(a.getType()) + "," +
                encode(a.getBreed()) + "," +
                encode(a.getAge()) + "," +
                encode(a.getGender()) + "," +
                encode(a.getSize()) + "," +
                encode(a.getAdoptionStatus()) + "," +
                encode(a.getDescription()) + "," +
                encode(a.getImageUrl()) + "," +
                encode(a.getVaccinationStatus()) + "," +
                encode(a.getSpayedNeutered()) + "," +
                encode(a.getDietaryNeeds()) + "," +
                encode(a.getBehavioralInformation()) + "," +
                encode(a.getSpecialCareRequirements())
            );
        }

        try {
            Files.write(animalsFile, lines);
        } catch (IOException e) {
            throw new RuntimeException("Could not save animals.", e);
        }
    }

    public List<animal> getAllAnimals() {
        return loadAnimals();
    }

    public animal findById(String id) {
        for (animal a : loadAnimals()) {
            if (a.getId().equals(id)) {
                return a;
            }
        }

        return null;
    }

    public void addAnimal(animal newAnimal) {
        List<animal> animals = loadAnimals();

        newAnimal.setId(UUID.randomUUID().toString());

        animals.add(newAnimal);
        saveAnimals(animals);
    }

    public void updateAnimal(animal updatedAnimal) {
        List<animal> animals = loadAnimals();

        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getId().equals(updatedAnimal.getId())) {
                animals.set(i, updatedAnimal);
                saveAnimals(animals);
                return;
            }
        }
    }

    public void deleteAnimal(String id) {
        List<animal> animals = loadAnimals();

        animals.removeIf(a -> a.getId().equals(id));

        saveAnimals(animals);
    }

    public List<animal> searchAnimals(String keyword) {
        List<animal> results = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return loadAnimals();
        }

        String search = keyword.toLowerCase();

        for (animal a : loadAnimals()) {
            if (a.getName().toLowerCase().contains(search) ||
                a.getBreed().toLowerCase().contains(search) ||
                a.getType().toLowerCase().contains(search) ||
                a.getGender().toLowerCase().contains(search) ||
                a.getAge().toLowerCase().contains(search) ||
                a.getSize().toLowerCase().contains(search)) {

                results.add(a);
            }
        }

        return results;
    }
}
