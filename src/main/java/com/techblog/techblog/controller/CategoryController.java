package com.techblog.techblog.controller;

import com.techblog.techblog.dto.CategoryDto;
import com.techblog.techblog.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public CategoryDto createCategory(@RequestBody CategoryDto dto){
        return categoryService.createCategory(dto);
    }

    @GetMapping
    public List<CategoryDto> getCategories(){
        return categoryService.getAllCategories();
    }
}