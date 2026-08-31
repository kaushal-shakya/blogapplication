package com.kaushal.blogapplication.services;

import com.kaushal.blogapplication.dto.CategoryDTO;

import java.util.List;


public interface CategoryService {
    CategoryDTO createCategory(CategoryDTO request);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);

    void deleteCategory(Long categoryId);

    CategoryDTO getCategoryById(Long categoryId);

    List<CategoryDTO> getAllCategories();
}
