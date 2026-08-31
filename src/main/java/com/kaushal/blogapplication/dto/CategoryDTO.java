package com.kaushal.blogapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryDTO {
    private Long categoryId;

    @NotBlank
    @Size(min = 4, message = "Category name must be at least 4 characters long")
    private String name;

    @NotBlank
    @Size(min=15, message = "Description must be greater than 15 characters long")
    private String description;
}
