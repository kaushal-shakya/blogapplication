package com.kaushal.blogapplication.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel {

    private String Name;

    private String Description;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Post> post = new ArrayList<>();
}
