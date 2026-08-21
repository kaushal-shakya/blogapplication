package com.kaushal.blogapplication.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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
}
