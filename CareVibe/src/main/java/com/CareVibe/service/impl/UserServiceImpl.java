package com.CareVibe.service.impl;

import com.CareVibe.model.CommunityPost;
import com.CareVibe.repository.CommunityPostRepository;
import com.CareVibe.service.CommunityPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommunityPostServiceImpl implements CommunityPostService {

    @Autowired
    private CommunityPostRepository communityPostRepository;

    @Override
    public List<CommunityPost> getAllPosts() {
        return communityPostRepository.findAll();
    }

    @Override
    public CommunityPost createPost(CommunityPost post) {
        return communityPostRepository.save(post);
    }

    @Override
    public CommunityPost likePost(Long id) {
        // Mengambil post berdasarkan ID, jika tidak ada maka melempar Exception
        CommunityPost post = communityPostRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post tidak ditemukan dengan ID: " + id));

        // Logika bisnis: Menambahkan jumlah likes
        post.setLikes(post.getLikes() + 1);

        // Menyimpan kembali perubahan ke database H2
        return communityPostRepository.save(post);
    }
}