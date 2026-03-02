package com.example.pakstanislav.service;

import com.example.pakstanislav.dto.*;
import com.example.pakstanislav.model.Post;
import com.example.pakstanislav.model.Profile;
import com.example.pakstanislav.model.User;
import com.example.pakstanislav.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponseDTO createUser(UserCreateDTO createDto) {
        User user = new User();
        user.setUsername(createDto.getUsername());
        user.setEmail(createDto.getEmail());

        if (createDto.getProfile() != null) {
            Profile profile = new Profile();
            profile.setBio(createDto.getProfile().getBio());
            profile.setPhoneNumber(createDto.getProfile().getPhoneNumber());
            user.setProfile(profile);
        }

        User savedUser = userRepository.save(user);

        return mapToResponseDTO(savedUser);
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        return mapToResponseDTO(user);
    }

    // Вспомогательный метод для маппинга в Response
    private UserResponseDTO mapToResponseDTO(User user) {
        UserResponseDTO response = new UserResponseDTO();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());

        if (user.getProfile() != null) {
            ProfileResponseDTO pDto = new ProfileResponseDTO();
            pDto.setId(user.getProfile().getId());
            pDto.setBio(user.getProfile().getBio());
            pDto.setPhoneNumber(user.getProfile().getPhoneNumber());
            response.setProfile(pDto);
        }

        if (user.getPosts() != null) {
            response.setPosts(user.getPosts().stream().map(post -> {
                PostResponseDTO postDto = new PostResponseDTO();
                postDto.setId(post.getId());
                postDto.setTitle(post.getTitle());
                postDto.setContent(post.getContent());
                return postDto;
            }).collect(Collectors.toList()));
        }

        return response;
    }
}