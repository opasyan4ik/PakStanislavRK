package com.example.pakstanislav.controller;

import com.example.pakstanislav.dto.PostCreateDTO;
import com.example.pakstanislav.dto.PostResponseDTO;
import com.example.pakstanislav.service.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<PostResponseDTO> createPost(
            @PathVariable Long userId,
            @Valid @RequestBody PostCreateDTO createDTO) {

        PostResponseDTO response = postService.createPost(userId, createDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public List<PostResponseDTO> getAllPosts() {
        return postService.getAllPosts();
    }
}