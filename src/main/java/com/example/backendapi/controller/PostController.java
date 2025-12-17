package com.example.backendapi.controller;

import com.example.backendapi.entity.Post;
import com.example.backendapi.repository.PostRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin // frontend'den (localhost:5173 vb.) CORS hatası olmadan erişim için
public class PostController {

    private final PostRepository postRepository;

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // TOKEN GEREKTİREN ENDPOINT
    @GetMapping
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        Post saved = postRepository.save(post);
        return ResponseEntity
                .created(URI.create("/api/posts/" + saved.getId()))
                .body(saved);
    }
}