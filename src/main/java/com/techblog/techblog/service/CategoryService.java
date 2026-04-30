package com.techblog.techblog.service;

import com.techblog.techblog.dto.CategoryDto;
import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto dto);

    List<CategoryDto> getAllCategories();

}