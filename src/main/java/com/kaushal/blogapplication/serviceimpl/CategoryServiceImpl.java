package com.kaushal.blogapplication.serviceimpl;

import com.kaushal.blogapplication.DTO.CategoryDTO;
import com.kaushal.blogapplication.entities.Category;
import com.kaushal.blogapplication.exceptions.ResourceNotFoundException;
import com.kaushal.blogapplication.repositories.CategoryRepository;
import com.kaushal.blogapplication.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(ModelMapper modelMapper, CategoryRepository categoryRepository) {
        this.modelMapper = modelMapper;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO request) {
        Category category = modelMapper.map(request, Category.class);
        category.setCreatedOn(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        category.setModifiedOn(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        Category addCategory = categoryRepository.save(category);
        return modelMapper.map(addCategory, CategoryDTO.class);
    }

    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
        Category categoryForUpdate = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category", "Category Id", categoryId));
        categoryForUpdate.setDescription(categoryDTO.getDescription());
        categoryForUpdate.setName(categoryDTO.getName());
        categoryForUpdate.setModifiedOn(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        Category categoryAfterUpdate = categoryRepository.save(categoryForUpdate);

        return modelMapper.map(categoryAfterUpdate, CategoryDTO.class);
    }

    @Override
    public void deleteCategory(Long categoryId) {

    }

    @Override
    public CategoryDTO getCategoryById(Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category" , "Category Id" , categoryId));
        return modelMapper.map(category, CategoryDTO.class);
    }

    @Override
    public List<CategoryDTO> getAllCategories() {
        List<Category> allCategories = categoryRepository.findAll();
        List<CategoryDTO> categoryDTOList = allCategories.stream().map(x -> modelMapper.map(x, CategoryDTO.class)).collect(Collectors.toList());
        return categoryDTOList;
    }
}
