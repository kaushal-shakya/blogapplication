package com.kaushal.blogapplication.config;

import com.kaushal.blogapplication.dto.CategoryDTO;
import com.kaushal.blogapplication.dto.PostDTO;
import com.kaushal.blogapplication.dto.UserDTO;
import com.kaushal.blogapplication.entities.Category;
import com.kaushal.blogapplication.entities.Post;
import com.kaushal.blogapplication.entities.User;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {

        ModelMapper modelMapper = new ModelMapper();

        // ==========================================
        // 1. POST MAPPINGS
        // ==========================================

        // Entity -> DTO
        modelMapper.addMappings(new PropertyMap<Post, PostDTO>() {
            @Override
            protected void configure() {
                map().setPostId(source.getId());
            }
        });

        // DTO -> Entity (Prevents update bugs)
        modelMapper.addMappings(new PropertyMap<PostDTO, Post>() {
            @Override
            protected void configure() {
                map().setId(source.getPostId());
            }
        });

        // ==========================================
        // 2. CATEGORY MAPPINGS
        // ==========================================

        // Entity -> DTO
        modelMapper.addMappings(new PropertyMap<Category, CategoryDTO>() {
            @Override
            protected void configure() {
                map().setCategoryId(source.getId());
            }
        });

        // DTO -> Entity
        modelMapper.addMappings(new PropertyMap<CategoryDTO, Category>() {
            @Override
            protected void configure() {
                map().setId(source.getCategoryId());
            }
        });

        // ==========================================
        // 3. USER MAPPINGS
        // ==========================================

        // Entity -> DTO
        modelMapper.addMappings(new PropertyMap<User, UserDTO>() {
            @Override
            protected void configure() {
                map().setUserId(source.getId());
            }
        });

        // DTO -> Entity
        modelMapper.addMappings(new PropertyMap<UserDTO, User>() {
            @Override
            protected void configure() {
                map().setId(source.getUserId());
            }
        });

        return modelMapper;
    }
}
