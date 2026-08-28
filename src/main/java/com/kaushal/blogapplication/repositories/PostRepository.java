package com.kaushal.blogapplication.repositories;

import com.kaushal.blogapplication.entities.Category;
import com.kaushal.blogapplication.entities.Post;
import com.kaushal.blogapplication.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findPostsByUser(User user);

    List<Category> findCategoriesByUser(Category category);
}
