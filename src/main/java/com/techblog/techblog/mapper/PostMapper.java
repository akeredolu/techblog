package com.techblog.techblog.mapper;

import com.techblog.techblog.dto.PostRequestDto;
import com.techblog.techblog.dto.PostResponseDto;
import com.techblog.techblog.entity.Post;

public class PostMapper {

    // Converts DTO (from frontend) to Entity (for Database)
    public static Post toEntity(PostRequestDto dto) {
        return Post.builder()
                .title(dto.getTitle())
                .content(dto.getContent())
                .author(dto.getAuthor())
                // Note: category is set in the ServiceImpl, not here
                .build();
    }

    // Converts Entity (from Database) to DTO (for Frontend)
    public static PostResponseDto toDto(Post post) {
        return PostResponseDto.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .author(post.getAuthor())
                .slug(post.getSlug()) 
                .createdAt(post.getCreatedAt())
                // Check if category exists before getting its name to avoid NullPointerException
                .categoryName(post.getCategory() != null ? post.getCategory().getName() : null)
                .build();
    }
}