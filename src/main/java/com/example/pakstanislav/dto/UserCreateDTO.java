package com.example.pakstanislav.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserCreateDTO {
    @NotBlank(message = "Имя пользователя обязательно")
    @Size(min = 2, message = "Минимум 2 символа")
    private String username;

    @Email(message = "Некорректный email")
    @NotBlank(message = "Email обязателен")
    private String email;

    private ProfileCreateDTO profile;
    public UserCreateDTO() {}

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ProfileCreateDTO getProfile() { return profile; }
    public void setProfile(ProfileCreateDTO profile) { this.profile = profile; }
}