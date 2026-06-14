package com.CareVibe.repository;

import com.CareVibe.model.CommunityPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommunityPostRepository extends JpaRepository<CommunityPost, Long> {
    // JpaRepository secara otomatis menyediakan fungsi CRUD seperti findAll(), save(), findById(), dll.
}