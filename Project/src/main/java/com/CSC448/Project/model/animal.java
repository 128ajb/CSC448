
package com.CSC448.Project.model;

public class animal {

    private String id;
    private String name;
    private String type;
    private String breed;
    private String age;
    private String gender;
    private String size;
    private String adoptionStatus;
    private String description;
    private String imageUrl;
    private String vaccinationStatus;
    private String spayedNeutered;
    private String dietaryNeeds;
    private String behavioralInformation;
    private String specialCareRequirements;

    public animal() {
    }

    public animal(String id, String name, String type, String breed,
                  String age, String gender, String size,
                  String adoptionStatus, String description,
                  String imageUrl, String vaccinationStatus,
                  String spayedNeutered, String dietaryNeeds,
                  String behavioralInformation,
                  String specialCareRequirements) {

        this.id = id;
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.size = size;
        this.adoptionStatus = adoptionStatus;
        this.description = description;
        this.imageUrl = imageUrl;
        this.vaccinationStatus = vaccinationStatus;
        this.spayedNeutered = spayedNeutered;
        this.dietaryNeeds = dietaryNeeds;
        this.behavioralInformation = behavioralInformation;
        this.specialCareRequirements = specialCareRequirements;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getAdoptionStatus() { return adoptionStatus; }
    public void setAdoptionStatus(String adoptionStatus) {
        this.adoptionStatus = adoptionStatus;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getVaccinationStatus() { return vaccinationStatus; }
    public void setVaccinationStatus(String vaccinationStatus) {
        this.vaccinationStatus = vaccinationStatus;
    }

    public String getSpayedNeutered() { return spayedNeutered; }
    public void setSpayedNeutered(String spayedNeutered) {
        this.spayedNeutered = spayedNeutered;
    }

    public String getDietaryNeeds() { return dietaryNeeds; }
    public void setDietaryNeeds(String dietaryNeeds) {
        this.dietaryNeeds = dietaryNeeds;
    }

    public String getBehavioralInformation() {
        return behavioralInformation;
    }
    public void setBehavioralInformation(String behavioralInformation) {
        this.behavioralInformation = behavioralInformation;
    }

    public String getSpecialCareRequirements() {
        return specialCareRequirements;
    }
    public void setSpecialCareRequirements(String specialCareRequirements) {
        this.specialCareRequirements = specialCareRequirements;
    }
}
