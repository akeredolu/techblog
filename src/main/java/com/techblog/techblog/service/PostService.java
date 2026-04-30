package com.techblog.techblog.service;

import com.techblog.techblog.dto.PostRequestDto;
import com.techblog.techblog.dto.PostResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PostService {

    PostResponseDto createPost(PostRequestDto dto);

    Page<PostResponseDto> getAllPosts(int page, int size, String sortBy);

    PostResponseDto getPostById(Long id);

    PostResponseDto getPostBySlug(String slug);

    void deletePost(Long id);

    List<PostResponseDto> searchPosts(String keyword);
}