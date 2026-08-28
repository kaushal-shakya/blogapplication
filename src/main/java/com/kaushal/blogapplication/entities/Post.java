package com.kaushal.blogapplication.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
@Table(name="Posts")
public class Post extends BaseModel {

    @NotBlank
    @Size(min=15, message = "Title must be longer than 15 characters")
    @Column(name = "post_title")
    private String title;
    private String content;
    private String imageName;
    private Date addedDate;

    //Requirement: On post creation we have to tell what is the post category and user.

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id") //
    private Category category;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;
}
