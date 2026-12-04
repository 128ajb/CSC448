package com.CSC448.Project.model;

public class application {

    private String id;
    private String userId;
    private String animalId;
    private String phone;
    private String address;
    private String reason;
    private String status;
    private String submittedAt;

    public application() {
    }

    public application(String id, String userId, String animalId,
                       String phone, String address, String reason,
                       String status, String submittedAt) {
        this.id = id;
        this.userId = userId;
        this.animalId = animalId;
        this.phone = phone;
        this.address = address;
        this.reason = reason;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAnimalId() {
        return animalId;
    }

    public void setAnimalId(String animalId) {
        this.animalId = animalId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(String submittedAt) {
        this.submittedAt = submittedAt;
    }
}