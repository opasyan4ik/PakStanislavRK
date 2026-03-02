package com.example.pakstanislav.service;

import com.example.pakstanislav.dto.PostCreateDTO;
import com.example.pakstanislav.dto.PostResponseDTO;
import com.example.pakstanislav.model.Post;
import com.example.pakstanislav.model.User;
import com.example.pakstanislav.repository.PostRepository;
import com.example.pakstanislav.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public PostResponseDTO createPost(Long userId, PostCreateDTO createDto) {
        User author = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        Post post = new Post();
        post.setTitle(createDto.getTitle());
        post.setContent(createDto.getContent());
        post.setAuthor(author);

        Post savedPost = postRepository.save(post);

        return mapToResponseDTO(savedPost);
    }

    public List<PostResponseDTO> getAllPosts() {
        return postRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private PostResponseDTO mapToResponseDTO(Post post) {
        PostResponseDTO response = new PostResponseDTO();
        response.setId(post.getId());
        response.setTitle(post.getTitle());
        response.setContent(post.getContent());
        return response;
    }
}