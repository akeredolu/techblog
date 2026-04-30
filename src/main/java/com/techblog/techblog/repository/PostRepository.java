package com.techblog.techblog.repository;

import com.techblog.techblog.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // Find a post by its slug
    Optional<Post> findBySlug(String slug);

    // Check if a slug already exists
    boolean existsBySlug(String slug);

    // Search posts by title containing keyword (case-insensitive)
    List<Post> findByTitleContainingIgnoreCase(String keyword);
}