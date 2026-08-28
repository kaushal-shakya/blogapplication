package com.kaushal.blogapplication.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@MappedSuperclass
public class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
    @Column(nullable = false, updatable = false )
    public LocalDateTime CreatedOn;
    @Column(nullable = false)
    public LocalDateTime ModifiedOn;
}
