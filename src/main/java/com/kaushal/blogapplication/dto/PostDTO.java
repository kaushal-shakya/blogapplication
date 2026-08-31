package com.kaushal.blogapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PostDTO {

    private Long postId;
    @NotBlank
    @Size(min=15, message = "Title must be longer than 10 characters.")
    private String title;

    @NotBlank
    @Size(min=100, message = "Content should be atleast 100 characters.")
    private String content;
    private String imageName;
    private Date addedDate;
    private CategoryDTO category;
    private UserDTO user;
}
