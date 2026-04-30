package com.techblog.techblog.service.impl;

import com.techblog.techblog.dto.PostRequestDto;
import com.techblog.techblog.dto.PostResponseDto;
import com.techblog.techblog.entity.Category;
import com.techblog.techblog.entity.Post;
import com.techblog.techblog.exception.ResourceNotFoundException;
import com.techblog.techblog.repository.CategoryRepository;
import com.techblog.techblog.repository.PostRepository;
import com.techblog.techblog.service.PostService;
import com.techblog.techblog.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository; // Added for Category lookup

    @Override
    public PostResponseDto createPost(PostRequestDto dto) {
        // 1. Map basic fields
        Post post = PostMapper.toEntity(dto);
        
        // 2. Fetch the Category from DB and set it to the Post
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + dto.getCategoryId()));
        post.setCategory(category);

        // 3. Set remaining fields
        post.setCreatedAt(LocalDateTime.now());
        post.setSlug(generateSlug(dto.getTitle()));

        // 4. Save and return mapped DTO
        Post saved = postRepository.save(post);
        return PostMapper.toDto(saved);
    }

    @Override
    public Page<PostResponseDto> getAllPosts(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        Page<Post> posts = postRepository.findAll(pageable);
        return posts.map(PostMapper::toDto);
    }

    @Override
    public PostResponseDto getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        return PostMapper.toDto(post);
    }

    @Override
    public PostResponseDto getPostBySlug(String slug) {
        Post post = postRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with slug: " + slug));
        return PostMapper.toDto(post);
    }

    @Override
    public void deletePost(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found with id: " + id));
        postRepository.delete(post);
    }

    @Override
    public List<PostResponseDto> searchPosts(String keyword) {
        List<Post> posts = postRepository.findByTitleContainingIgnoreCase(keyword);
        // Using PostMapper here to avoid manual mapping and ensure categoryName is included
        return posts.stream()
                .map(PostMapper::toDto)
                .collect(Collectors.toList());
    }

    private String generateSlug(String title) {
        String baseSlug = title
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-");

        String slug = baseSlug;
        int count = 1;

        while (postRepository.existsBySlug(slug)) {
            slug = baseSlug + "-" + count++;
        }

        return slug;
    }
}