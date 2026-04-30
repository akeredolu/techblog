package com.techblog.techblog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull; // Added this
import lombok.Data;

@Data
public class PostRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Content is required")
    private String content;

    @NotBlank(message = "Author is required")
    private String author;

    @NotNull(message = "Category ID is required") // Added this
    private Long categoryId;
}