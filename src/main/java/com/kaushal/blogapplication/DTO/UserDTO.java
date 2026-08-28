package com.kaushal.blogapplication.DTO;

import com.kaushal.blogapplication.entities.Post;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class UserDTO {

    private Long id;

    @NotBlank
    @Size(min=4, message = "Username must be min of 4 characters")
    private String name;

    @NotBlank
    @Email(message = "Email address is not valid")
    private String email;

    @NotBlank // checks for at least one non-whitespace character
    @Size(min=3, max = 10)
    private String password;

    @Positive
    private int age;

    @Pattern(regexp = "M|F", message = "Gender must be MALE or FEMALE")
    private String gender;

    private List<Post> posts;
}
