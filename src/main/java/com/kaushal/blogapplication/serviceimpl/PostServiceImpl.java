package com.kaushal.blogapplication.serviceimpl;

import com.kaushal.blogapplication.dto.PostDTO;
import com.kaushal.blogapplication.entities.Category;
import com.kaushal.blogapplication.entities.Post;
import com.kaushal.blogapplication.entities.User;
import com.kaushal.blogapplication.exceptions.ResourceNotFoundException;
import com.kaushal.blogapplication.repositories.CategoryRepository;
import com.kaushal.blogapplication.repositories.PostRepository;
import com.kaushal.blogapplication.repositories.UserRepository;
import com.kaushal.blogapplication.services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

        var userId = postDTO.getUser().getUserId(); // fetch user id
        var categoryId = postDTO.getCategory().getCategoryId(); // fetch category id

        Optional<User> userOptional = userRepository.findById(userId); // Find by user id
        User user = userOptional.orElseGet(() -> userRepository.save(modelMapper.map(postDTO.getUser(), User.class))); // If value is present return it else execute the lambda expression (Supplier) to compute the default value.

        Optional<Category> categoryOptional = categoryRepository.findById(categoryId); // Find by category id
        Category category = categoryOptional.orElseGet(() -> categoryRepository.save(modelMapper.map(postDTO.getCategory(), Category.class))); //If value is present return it else execute the lambda expression to compute the default value.

        Post post = modelMapper.map(postDTO, Post.class);
        post.setImageName("default.png");
        post.setAddedDate(new Date());
        post.setUser(user);
        post.setCategory(category);
        Post newPost = postRepository.save(post);

        return modelMapper.map(newPost, PostDTO.class);
    }

    @Override
    public PostDTO updatePost(PostDTO postDTO, Long postId) {

        Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("post", "post id", postId));
        post.setTitle(postDTO.getTitle());
        post.setContent(postDTO.getContent());
        post.setImageName(postDTO.getImageName());

        Post updatePost = postRepository.save(post);
        return modelMapper.map(updatePost, PostDTO.class);
    }

    @Override
    public void deletePost(Long postId) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("post", "post id", postId));
        postRepository.delete(post);
        return;
    }

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll().stream().map(x -> modelMapper.map(x, PostDTO.class)).toList();
    }

    @Override
    public List<PostDTO> getPostById(Long id) {
        return List.of();
    }

    @Override
    public List<PostDTO> getAllPostByCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new ResourceNotFoundException("Category", "category id", categoryId));
        List<Post> posts = postRepository.findByCategory(category);
        List<PostDTO> postDTOs = posts.stream().map((x) -> modelMapper.map(x, PostDTO.class)).collect(Collectors.toList());
        return postDTOs;
    }

    @Override
    public List<PostDTO> getAllPostsByUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("user", "user id", userId));
        List<Post> posts = postRepository.findByUser(user);
        List<PostDTO> postDTOs = posts.stream().map(x-> modelMapper.map(x, PostDTO.class)).toList();
        return postDTOs;
    }

    @Override
    public List<PostDTO> searchPosts(String keyword) {
        return List.of();
    }
}
