package com.kaushal.blogapplication.controller;

import com.kaushal.blogapplication.DTO.CategoryDTO;
import com.kaushal.blogapplication.DTO.CustomResponse;
import com.kaushal.blogapplication.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/create")
    public ResponseEntity<CategoryDTO> createCategory(@Valid @RequestBody CategoryDTO categoryDTORequest) {
         CategoryDTO categoryDTO = categoryService.createCategory(categoryDTORequest);
         return new ResponseEntity<>(categoryDTO, HttpStatus.CREATED);
    }

    @PutMapping("/update/{categoryId}")
    public ResponseEntity<CategoryDTO> updateCategory(@Valid @RequestBody CategoryDTO categoryDTORequest, @PathVariable Long categoryId) {
        CategoryDTO categoryDTO = categoryService.updateCategory(categoryDTORequest, categoryId);
        return new ResponseEntity<>(categoryDTO, HttpStatus.OK);
    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<List<CategoryDTO>> getAllCategories(){
        List<CategoryDTO> categoryList = categoryService.getAllCategories();
        if (categoryList.isEmpty())
            return new ResponseEntity<>(categoryList, HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(categoryList);
    }

    @GetMapping("/getById/{categoryId}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long categoryId) {
        CategoryDTO categoryDTO = categoryService.getCategoryById(categoryId);
        return ResponseEntity.ok(categoryDTO);
    }

    @DeleteMapping("/deleteCategory/{categoryId}")
    public ResponseEntity<CustomResponse> deleteCategory(@PathVariable Long categoryId) {
        categoryService.deleteCategory(categoryId);
        return new ResponseEntity<CustomResponse>(new CustomResponse(HttpStatus.NOT_FOUND,"Category Deleted successfully.", true), HttpStatus.OK);
    }

}
