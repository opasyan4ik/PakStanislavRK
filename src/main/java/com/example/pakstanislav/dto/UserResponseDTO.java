package com.example.pakstanislav.dto;

import java.util.List;

public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private ProfileResponseDTO profile;
    private List<PostResponseDTO> posts;

    public UserResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public ProfileResponseDTO getProfile() { return profile; }
    public void setProfile(ProfileResponseDTO profile) { this.profile = profile; }

    public List<PostResponseDTO> getPosts() { return posts; }
    public void setPosts(List<PostResponseDTO> posts) { this.posts = posts; }
}