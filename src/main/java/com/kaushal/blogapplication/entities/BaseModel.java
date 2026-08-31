package com.kaushal.blogapplication.entities;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;


@Getter
@Setter
@MappedSuperclass
public class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
    @Column(nullable = false, updatable = false)
    public LocalDateTime CreatedOn = LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS);
    @Column(nullable = false, updatable = true)
    public LocalDateTime ModifiedOn = LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS);
}
