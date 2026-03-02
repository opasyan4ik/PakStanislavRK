package com.example.pakstanislav.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProfileCreateDTO {
    private String bio;

    @NotBlank(message = "Телефон не может быть пустым")
    private String phoneNumber;

    public ProfileCreateDTO() {}

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}