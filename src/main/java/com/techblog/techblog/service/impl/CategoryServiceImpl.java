package com.techblog.techblog.service.impl;

import com.techblog.techblog.dto.CategoryDto;
import com.techblog.techblog.entity.Category;
import com.techblog.techblog.repository.CategoryRepository;
import com.techblog.techblog.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public CategoryDto createCategory(CategoryDto dto) {

        Category category = new Category();
        category.setName(dto.getName());

        Category saved = categoryRepository.save(category);

        CategoryDto response = new CategoryDto();
        response.setId(saved.getId());
        response.setName(saved.getName());

        return response;
    }

    @Override
    public List<CategoryDto> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(cat -> {
                    CategoryDto dto = new CategoryDto();
                    dto.setId(cat.getId());
                    dto.setName(cat.getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
