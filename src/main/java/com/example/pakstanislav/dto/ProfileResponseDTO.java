package com.example.pakstanislav.dto;

public class ProfileResponseDTO {
    private Long id;
    private String bio;
    private String phoneNumber;

    public ProfileResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}