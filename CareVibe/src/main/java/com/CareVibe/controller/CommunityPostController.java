package com.CareVibe.controller;

import com.CareVibe.model.CommunityPost;
import com.CareVibe.service.CommunityPostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class CommunityPostController {

    @Autowired
    private CommunityPostService communityPostService;

    // Endpoint untuk mengambil seluruh postingan komunitas
    // URL: GET http://localhost:8080/api/posts
    @GetMapping
    public ResponseEntity<List<CommunityPost>> getAllPosts() {
        List<CommunityPost> posts = communityPostService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    // Endpoint untuk membuat postingan baru (dilengkapi dengan@Valid untuk Kriteria Validasi)
    // URL: POST http://localhost:8080/api/posts
    @PostMapping
    public ResponseEntity<CommunityPost> createPost(@Valid @RequestBody CommunityPost post) {
        CommunityPost savedPost = communityPostService.createPost(post);
        return ResponseEntity.ok(savedPost);
    }

    // Endpoint untuk menyukai (like) suatu postingan
    // URL: PUT http://localhost:8080/api/posts/{id}/like
    @PutMapping("/{id}/like")
    public ResponseEntity<?> likePost(@PathVariable Long id) {
        try {
            CommunityPost updatedPost = communityPostService.likePost(id);
            return ResponseEntity.ok(updatedPost);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}