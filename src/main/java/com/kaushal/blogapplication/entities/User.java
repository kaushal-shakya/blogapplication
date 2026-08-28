package com.kaushal.blogapplication.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name="User")
@ToString
public class User extends BaseModel {

    @Column(name="Name")
    private String name;
    private String email;
    private String password;
    private int age;

    @ToString.Exclude // exclude the gender from auto-generated toString method
    private String gender;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Post> postList  = new ArrayList<>();
}
