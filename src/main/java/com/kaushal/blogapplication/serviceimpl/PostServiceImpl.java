package com.kaushal.blogapplication.serviceimpl;

import com.kaushal.blogapplication.DTO.PostDTO;
import com.kaushal.blogapplication.repositories.CategoryRepository;
import com.kaushal.blogapplication.repositories.PostRepository;
import com.kaushal.blogapplication.repositories.UserRepository;
import com.kaushal.blogapplication.services.PostService;
import jakarta.validation.constraints.NotNull;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public PostServiceImpl(PostRepository postRepository, ModelMapper modelMapper, UserRepository userRepository, CategoryRepository categoryRepository) {
        this.postRepository = postRepository;
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public PostDTO createPost(PostDTO postDTO) {

        var userId = postDTO.getUser().getId();
        var categoryId = postDTO.getCategory().getId();




        return null;
    }

    @Override
    public PostDTO updatePost(PostDTO postDTO, Long id) {
        return null;
    }

    @Override
    public void deletePost(Long id) {

    }

    @Override
    public List<PostDTO> getAllPosts() {
        return List.of();
    }

    @Override
    public List<PostDTO> getPostById(Long id) {
        return List.of();
    }

    @Override
    public List<PostDTO> getAllPostByCategory(Long categoryId) {
        return List.of();
    }

    @Override
    public List<PostDTO> getAllPostsByUser(Long userId) {
        return List.of();
    }

    @Override
    public List<PostDTO> searchPosts(String keyword) {
        return List.of();
    }
}
