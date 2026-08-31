package com.kaushal.blogapplication.controller;

import com.kaushal.blogapplication.dto.CustomResponse;
import com.kaushal.blogapplication.dto.PostDTO;
import com.kaushal.blogapplication.services.PostService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/posts")
public class PostController {

    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/create")
    public ResponseEntity<PostDTO> createPost(@Valid @RequestBody PostDTO postDTO) {
        PostDTO createPost = postService.createPost(postDTO);
        return new ResponseEntity<PostDTO>(createPost, HttpStatus.CREATED);
    }

    @PutMapping("/update/{postId}")
    public ResponseEntity<PostDTO> updatePost(@Valid @RequestBody PostDTO postDTO, @PathVariable long postId) {
        PostDTO updatePost = postService.updatePost(postDTO, postId);
        return new ResponseEntity<PostDTO>(updatePost, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<CustomResponse> deletePost(@PathVariable long postId) {
        postService.deletePost(postId);
        return  new ResponseEntity<CustomResponse>(new CustomResponse(HttpStatus.OK, "Post Deleted successfully.", true), HttpStatus.OK);
    }

    @GetMapping("/getPostsByCategory/{categoryId}")
    public ResponseEntity<List<PostDTO>> getPostsByCategory(@PathVariable long categoryId) {
        List<PostDTO> postDTOList =  postService.getAllPostByCategory(categoryId);
        return ResponseEntity.ok(postDTOList);
    }

    @GetMapping("/getPostsByUser/{userId}")
    public ResponseEntity<List<PostDTO>> getPostsByUser(@PathVariable long userId) {
        List<PostDTO> postDTOList = postService.getAllPostsByUser(userId);
        return ResponseEntity.ok(postDTOList);
    }

    @GetMapping("/")
    public ResponseEntity<List<PostDTO>> getAllPosts() {
        List<PostDTO> postDTOList =  postService.getAllPosts();
        return new ResponseEntity<List<PostDTO>>(postDTOList, HttpStatus.OK);
    }
}
