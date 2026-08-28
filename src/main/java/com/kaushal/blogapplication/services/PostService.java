package com.kaushal.blogapplication.services;

import com.kaushal.blogapplication.DTO.PostDTO;
import com.kaushal.blogapplication.entities.Post;

import java.util.List;

public interface PostService {

    //create
    PostDTO createPost(PostDTO postDTO);
    //update
    PostDTO updatePost(PostDTO postDTO, Long id);
    //delete
    void deletePost(Long id);
    //get all posts
    List<PostDTO> getAllPosts();
    //get single posts
    List<PostDTO> getPostById(Long id);
    //get all posts by category
    List<PostDTO> getAllPostByCategory(Long categoryId);
    //get all posts by user
    List<PostDTO> getAllPostsByUser(Long userId);
    //search post
    List<PostDTO> searchPosts(String keyword);
}
